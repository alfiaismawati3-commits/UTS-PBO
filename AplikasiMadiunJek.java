public class AplikasiMadiunJek {
 
    public static void main(String[] args) {
 
        System.out.println("==APLIKASI MADIUN-JEK==");
        System.out.println("Selamat datang di Madiun-Jek, layanan transportasi online terpercaya di Kota Madiun!");
        System.out.println();

        // Polymorphism
        LayananTransportasi[] layanan = new LayananTransportasi[4];
 
        // Skenario 1: Motor - saldo cukup
        layanan[0] = new MadiunMotor("Budi Santoso", 5, 50000);
 
        // Skenario 2: Motor - saldo TIDAK cukup
        layanan[1] = new MadiunMotor("Eko Prasetyo", 10, 5000);
 
        // Skenario 3: Mobil - saldo cukup
        layanan[2] = new MadiunMobil("Hendra Wijaya", 8, 100000);
 
        // Skenario 4: Mobil - jarak tidak valid (test validasi -> default 1 km)
        layanan[3] = new MadiunMobil("Sari Dewi", -3, 200000);
 
        // Looping
        for (LayananTransportasi lt : layanan) {
            System.out.println("----------------------------------------------");
            System.out.println("Tarif dihitung: Rp " + lt.hitungTarif());
 
            if (lt instanceof MadiunMotor) {
                ((MadiunMotor) lt).prosesTransaksi();
            } 
            else if (lt instanceof MadiunMobil) {
                ((MadiunMobil) lt).prosesTransaksi();
            }
 
            System.out.println("----------------------------------------------");
            System.out.println();
        }
    }
}