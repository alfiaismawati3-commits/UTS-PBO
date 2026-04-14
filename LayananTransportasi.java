public abstract class LayananTransportasi {
 
    // Atribut Protected: dapat diakses oleh subclass
    protected String namaDriver;
    protected double jarak;
    protected double saldoUser;
 
    // Constructor: menginisialisasi ketiga atribut
    public LayananTransportasi(String namaDriver, double jarak, double saldoUser) {
        this.namaDriver = namaDriver;
        this.saldoUser = saldoUser;
 
        if (jarak <= 0) {
            System.out.println("Peringatan: Jarak tidak valid, diset ke default 1 km.");
            this.jarak = 1;
        } else {
            this.jarak = jarak;
        }
    }
 
    // Abstract Method: wajib di-override oleh setiap subclass
    public abstract double hitungTarif();
}