import java.sql.*;
import java.util.Date;
import java.util.Scanner;

public class Transaksi {
    private static Scanner sc = new Scanner(System.in);

    // Polymorphism: Total_harga
    public int hitungTotal_harga(int Jumlah, int Harga) {
        return Jumlah * Harga;
    }

    public void tambahTransaksi() {
        try (Connection conn = Koneksi.getConnection()) {
            System.out.print("Kode_produk: ");
            String Kode_produk = sc.nextLine();
            System.out.print("Jumlah: ");
            int Jumlah = sc.nextInt();
            sc.nextLine();

            String sql = "SELECT Harga_jual, Stok FROM produk WHERE Kode_produk=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, Kode_produk);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                int Harga = rs.getInt("Harga_jual");
                int Stok = rs.getInt("Stok");
                if (Jumlah > Stok) {
                    System.out.println("Stok tidak cukup!");
                    return;
                }
                int Total_harga = hitungTotal_harga(Jumlah, Harga);

                sql = "INSERT INTO transaksi (Kode_produk, Jumlah, Total_harga, Tanggal) VALUES (?,?,?,?)";
                pst = conn.prepareStatement(sql);
                pst.setString(1, Kode_produk);
                pst.setInt(2, Jumlah);
                pst.setInt(3, Total_harga);
                pst.setDate(4, new java.sql.Date(new Date().getTime()));
                pst.executeUpdate();

                sql = "UPDATE produk SET Stok=? WHERE Kode_produk=?";
                pst = conn.prepareStatement(sql);
                pst.setInt(1, Stok - Jumlah);
                pst.setString(2, Kode_produk);
                pst.executeUpdate();

                System.out.println("Transaksi berhasil! Total_harga: " + Total_harga);
            } else {
                System.out.println("Kode_produk tidak ditemukan!");
            }
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }

    public void laporanPenjualan() {
        try (Connection conn = Koneksi.getConnection()) {
            String sql = "SELECT * FROM transaksi";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            int Total_harga_Penjualan = 0;

            System.out.println(
                    "============================= LAPORAN PENJUALAN =====================================");
            System.out.println(
                    "|----+--------------------+--------------------+-------------------+----------------|");
            System.out.println(
                    "| ID | KODE PRODUK        | JUMLAH             | TOTAL HARGA       | TANGGAL        |");
            System.out.println(
                    "|----+--------------------+--------------------+-------------------+----------------|");

            while (rs.next()) {
                System.out.printf("| %-2d | %-18s | %-18d | %-17d | %-14s |\n",
                        rs.getInt("ID"),
                        rs.getString("Kode_produk"),
                        rs.getInt("Jumlah"),
                        rs.getInt("Total_harga"),
                        rs.getDate("Tanggal"));

                Total_harga_Penjualan += rs.getInt("Total_harga");
            }

            System.out.println(
                    "-------------------------------------------------------------------------------------");
            System.out.printf("Total PENJUALAN: %d\n", Total_harga_Penjualan);
            System.out.println(
                    "-------------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }
}
