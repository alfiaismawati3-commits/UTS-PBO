public class MadiunMobil extends LayananTransportasi {
 
    private static final double TARIF_PER_KM   = 5000;
    private static final int    DUA_DIGIT_NIM  = 5;    // 2 digit terakhir NIM 254311005
    private static final double BIAYA_ADMIN    = 3000 + (DUA_DIGIT_NIM * 100); // = 3.500
 
    // Constructor
    public MadiunMobil(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }
 
    // Override hitungTarif: (Rp 5.000 x jarak) + biaya admin
    @Override
    public double hitungTarif() {
        return (TARIF_PER_KM * jarak) + BIAYA_ADMIN;
    }
 
    // Method prosesTransaksi dengan validasi saldo
    public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh ALFIA NUR ISMAWATI - 254311005 ===");
 
        double totalBayar = hitungTarif();
 
        if (saldoUser >= totalBayar) {
            saldoUser -= totalBayar;
            System.out.println("Jenis Layanan  : Madiun Mobil");
            System.out.println("Nama Driver    : " + namaDriver);
            System.out.println("Jarak          : " + jarak + " km");
            System.out.println("Biaya Admin    : Rp " + BIAYA_ADMIN);
            System.out.println("Total Bayar    : Rp " + totalBayar);
            System.out.println("Sisa Saldo     : Rp " + saldoUser);
        } else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!");
        }
    }
}