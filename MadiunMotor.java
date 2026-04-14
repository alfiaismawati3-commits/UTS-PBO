public class MadiunMotor extends LayananTransportasi {
    private static final double TARIF_PER_KM = 2500;
 
    public MadiunMotor(String namaDriver, double jarak, double saldoUser) {
        super(namaDriver, jarak, saldoUser);
    }
 
    // Override hitungTarif: Rp 2.500 x jarak
    @Override
    public double hitungTarif() {
        return TARIF_PER_KM * jarak;
    }
 
    // Method prosesTransaksi dengan validasi saldo
    public void prosesTransaksi() {
        System.out.println("=== Transaksi oleh ALFIA NUR ISMAWATI - 254311005 ===");
 
        double totalBayar = hitungTarif();
 
        if (saldoUser >= totalBayar) {
            saldoUser -= totalBayar;
            System.out.println("Jenis Layanan  : Madiun Motor");
            System.out.println("Nama Driver    : " + namaDriver);
            System.out.println("Jarak          : " + jarak + " km");
            System.out.println("Total Bayar    : Rp " + totalBayar);
            System.out.println("Sisa Saldo     : Rp " + saldoUser);
        } 
        else {
            System.out.println("Gagal: Saldo tidak mencukupi untuk perjalanan ini!");
        }
    }
}