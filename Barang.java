import java.util.Date;

public class Barang {
    protected String Kode_produk;
    protected String Nama_produk;
    protected String Kategori;
    protected int hargaBeli;
    protected int Harga_jual;
    protected int Stok;
    protected Date Tanggal_kadaluwarsa;

    public Barang(String Kode_produk, String Nama_produk, String Kategori,
            int hargaBeli, int Harga_jual, int Stok, Date Tanggal_kadaluwarsa) {
        this.Kode_produk = Kode_produk;
        this.Nama_produk = Nama_produk;
        this.Kategori = Kategori;
        this.hargaBeli = hargaBeli;
        this.Harga_jual = Harga_jual;
        this.Stok = Stok;
        this.Tanggal_kadaluwarsa = Tanggal_kadaluwarsa;
    }

    // ===== GETTER =====
    public String getKode_produk() {
        return Kode_produk;
    }

    public String getNama_produk() {
        return Nama_produk;
    }

    public String getKategori() {
        return Kategori;
    }

    public int getHarga_jual() {
        return Harga_jual;
    }

    public int getStok() {
        return Stok;
    }

    public Date getTanggal_kadaluwarsa() {
        return Tanggal_kadaluwarsa;
    }

    // ===== SETTER =====
    public void setKode_produk(String Kode_produk) {
        this.Kode_produk = Kode_produk;
    }

    public void setNama_produk(String Nama_produk) {
        this.Nama_produk = Nama_produk;
    }

    public void setKategori(String Kategori) {
        this.Kategori = Kategori;
    }

    public void setHargaBeli(int hargaBeli) {
        if (hargaBeli >= 0) {
            this.hargaBeli = hargaBeli;
        }
    }

    public void setHarga_jual(int Harga_jual) {
        if (Harga_jual >= 0) {
            this.Harga_jual = Harga_jual;
        }
    }

    public void setStok(int Stok) {
        if (Stok >= 0) {
            this.Stok = Stok;
        }
    }

    public void setTanggal_kadaluwarsa(Date Tanggal_kadaluwarsa) {
        this.Tanggal_kadaluwarsa = Tanggal_kadaluwarsa;
    }
}
