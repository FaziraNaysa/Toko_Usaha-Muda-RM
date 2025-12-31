import java.util.Scanner;
import java.util.Date;
import java.text.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Produk extends Barang implements CRUD {
    private static Scanner sc = new Scanner(System.in);
    private ArrayList<Barang> daftarBarang = new ArrayList<>();

    public Produk(String Kode_produk, String Nama_produk, String Kategori, int Harga_beli, int Harga_jual,
            int Stok, Date Tanggal_kadaluwarsa) {
        super(Kode_produk, Nama_produk, Kategori, Harga_beli, Harga_jual, Stok, Tanggal_kadaluwarsa);
    }

    @Override
    public void tambahBarang() {
        try (Connection conn = Koneksi.getConnection()) {
            System.out.print("Kode_produk: ");
            String Kode_produk = sc.nextLine();
            System.out.print("Nama_produk: ");
            String Nama_produk = sc.nextLine();
            System.out.print("Kategori: ");
            String Kategori = sc.nextLine();
            System.out.print("Harga Beli: ");
            int hb = sc.nextInt();
            System.out.print("Harga Jual: ");
            int hj = sc.nextInt();
            System.out.print("Stok: ");
            int Stok = sc.nextInt();
            sc.nextLine();
            System.out.print("Expired (yyyy-MM-dd): ");
            String expStr = sc.nextLine();

            DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            Date expired = df.parse(expStr);

            String sql = "INSERT INTO produk VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, Kode_produk);
            pst.setString(2, Nama_produk);
            pst.setString(3, Kategori);
            pst.setInt(4, hb);
            pst.setInt(5, hj);
            pst.setInt(6, Stok);
            pst.setDate(7, new java.sql.Date(expired.getTime()));
            pst.executeUpdate();

            System.out.println("Barang berhasil ditambahkan!");
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        } catch (ParseException e) {
            System.out.println("Format tanggal salah!");
        }
    }

    @Override
    public void lihatBarang() {
        try (Connection conn = Koneksi.getConnection()) {
            String sql = "SELECT * FROM produk";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            daftarBarang.clear();
            while (rs.next()) {
                Barang b = new Barang(
                        rs.getString("Kode_produk"),
                        rs.getString("Nama_produk"),
                        rs.getString("Kategori"),
                        rs.getInt("Harga_beli"),
                        rs.getInt("Harga_jual"),
                        rs.getInt("Stok"),
                        rs.getDate("Tanggal_kadaluwarsa"));

                daftarBarang.add(b);
            }
            // === SORT OTOMATIS BERDASARKAN KATEGORI ===
            Collections.sort(daftarBarang, Comparator.comparing(Barang::getKategori));
            System.out.println(
                    "|--------------+---------------------------------+----------------+--------+------------+----------------|");
            System.out.println(
                    "| KODE         | NAMA PRODUK                     | Kategori       | Stok   | HARGA JUAL | EXPIRED        |");
            System.out.println(
                    "|--------------+---------------------------------+----------------+--------+------------+----------------|");
            int Total = daftarBarang.size();

            for (Barang b : daftarBarang) {
                System.out.printf("|%-14s| %-32s| %-15s| %-7d| %-11d| %-15s|\n",
                        b.getKode_produk(),
                        b.getNama_produk(),
                        b.getKategori(),
                        b.getStok(),
                        b.getHarga_jual(),
                        b.getTanggal_kadaluwarsa());

            }
            System.out.println(
                    "|--------------+---------------------------------+----------------+--------+------------+----------------|");
            System.out.println("Total DATA : " + Total);
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }

    @Override
    public void updateBarang() {
        try (Connection conn = Koneksi.getConnection()) {
            System.out.print("Masukkan Kode_produk barang yang ingin diupdate: ");
            String Kode_produk = sc.nextLine();
            System.out.print("Harga Beli baru: ");
            int hb = sc.nextInt();
            sc.nextLine();
            System.out.print("Harga Jual baru: ");
            int hj = sc.nextInt();
            System.out.print("Stok baru: ");
            int Stok = sc.nextInt();
            sc.nextLine();
            System.out.print("Tanggal Kadaluwarsa baru (yyyy-MM-dd): ");
            String expStr = sc.nextLine();
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
            Date expired = df.parse(expStr);

            String sql = "UPDATE produk SET Harga_beli=?, Harga_jual=?, Stok=?, Tanggal_kadaluwarsa=? WHERE Kode_produk=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, hb);
            pst.setInt(2, hj);
            pst.setInt(3, Stok);
            pst.setDate(4, new java.sql.Date(expired.getTime()));
            pst.setString(5, Kode_produk);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Update berhasil!");
            else
                System.out.println("Kode_produk barang tidak ditemukan!");
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        } catch (ParseException e) {
            System.out.println("Format tanggal salah!");
        }
    }

    @Override
    public void hapusBarang() {
        try (Connection conn = Koneksi.getConnection()) {
            System.out.print("Masukkan Kode_produk barang yang ingin dihapus: ");
            String Kode_produk = sc.nextLine();
            String sql = "DELETE FROM produk WHERE Kode_produk=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, Kode_produk);
            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Barang berhasil dihapus!");
            else
                System.out.println("Kode_produk barang tidak ditemukan!");
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }

    @Override
    public void cariBarang(String keyword) {
        try (Connection conn = Koneksi.getConnection()) {
            String sql = "SELECT * FROM produk WHERE Nama_produk LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            System.out.println(
                    "|--------------+-------------------------------+--------------+--------+------------+----------------|");
            System.out.println(
                    "| KODE         | NAMA PRODUK                   | Kategori     | Stok   | HARGA JUAL | EXPIRED        |");
            System.out.println(
                    "|--------------+-------------------------------+--------------+--------+------------+----------------|");

            boolean ada = false; // Flag untuk cek apakah ada produk
            while (rs.next()) {
                ada = true; // Set flag jadi true jika ada pruduk yang ditemukan
                System.out.printf("|%-10s | %-29s |%-13s |%-7d |%-11d |%-16s|\n",
                        rs.getString("Kode_produk"),
                        rs.getString("Nama_produk"),
                        rs.getString("Kategori"),
                        rs.getInt("Stok"),
                        rs.getInt("Harga_jual"),
                        rs.getDate("Tanggal_kadaluwarsa"));

                // Jika produk tidak ditemukan
                if (!ada) {
                    System.out.println("Produk tidak tersedia");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }

    public void cekExpired() {
        try (Connection conn = Koneksi.getConnection()) {
            String sql = "SELECT * FROM produk";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            Date today = new Date();
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd");

            System.out.println("================== PRODUK KADALUWARSA / MENDEKATI KADALUWARSA=================");
            System.out.println(
                    "|--------------+-------------------------------+---------------+-------------|");
            System.out.println(
                    "| KODE         | NAMA PRODUK                   | TANGGAL EXP   | SISA HARI   |");
            System.out.println(
                    "|--------------+-------------------------------+---------------+-------------|");

            while (rs.next()) {
                Date exp = rs.getDate("tanggal_kadaluwarsa");
                long diff = exp.getTime() - today.getTime();
                long days = diff / (1000 * 60 * 60 * 24);
                if (days <= 30) {
                    System.out.printf("|%-13s |%-31s|%-14s |%-12d |%n",
                            rs.getString("kode_produk"),
                            rs.getString("nama_produk"),
                            df.format(exp), days);
                }
            }
            System.out.println("|----------------------------------------------------------------------------|");
        } catch (SQLException e) {
            System.out.println("Error database: " + e.getMessage());
        }
    }
}
