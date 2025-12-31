import java.util.Scanner;
import java.util.Date;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Produk p = new Produk("", "", "", 0, 0, 0, new Date());
        Transaksi tr = new Transaksi();
        int pilih = 0;
        do {
            System.out.println("=== MENU USAHA MUDA RM ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Lihat Barang");
            System.out.println("3. Update Barang");
            System.out.println("4. Transaksi Penjualan");
            System.out.println("5. Cek Expired");
            System.out.println("6. Laporan Penjualan & Keuntungan");
            System.out.println("7. Cari Barang");
            System.out.println("8. Hapus Barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    p.tambahBarang();
                    break;
                case 2:
                    p.lihatBarang();
                    break;
                case 3:
                    p.updateBarang();
                    break;
                case 4:
                    tr.tambahTransaksi();
                    break;
                case 5:
                    p.cekExpired();
                    break;
                case 6:
                    tr.laporanPenjualan();
                    break;
                case 7:
                    System.out.print("Masukkan keyword: ");
                    String kw = sc.nextLine();
                    p.cariBarang(kw);
                    break;
                case 8:
                    p.hapusBarang();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
                    break;
            }
        } while (pilih != 0);
    }
}
