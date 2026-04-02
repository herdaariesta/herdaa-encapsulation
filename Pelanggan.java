class Pelanggan {
    private String nama;
    private String noPelanggan;
    private double saldo;
    private String pin;
    private int salah = 0;
    private boolean blokir = false;

    public Pelanggan(String nama, String noPelanggan, double saldo, String pin) {
        this.nama = nama;
        this.noPelanggan = noPelanggan;
        this.saldo = saldo;
        this.pin = pin;
    }

    public boolean cekPIN(String input) {
        if (blokir) {
            System.out.println("AKUN SUDAH DIBLOKIR.");
            return false;
        }

        if (pin.equals(input)) {
            salah = 0;
            return true;
        } else {
            salah++;
            System.out.println("PIN ANDA SALAH!");

            if (salah >= 3) {
                blokir = true;
                System.out.println("AKUN ANDA DIBLOKIR KARNA 3x SALAH PIN.");
            }
            return false;
        }
    }

    private String jenis() {
        String kode = noPelanggan.substring(0, 2);

        if (kode.equals("38")) return "Silver";
        else if (kode.equals("56")) return "Gold";
        else if (kode.equals("74")) return "Platinum";
        else return "Tidak diketahui";
    }

    private double cashback(double belanja) {
        String j = jenis();

        if (j.equals("Silver")) {
            if (belanja > 1000000) return belanja * 0.05;
        } 
        else if (j.equals("Gold")) {
            if (belanja > 1000000) return belanja * 0.07;
            else return belanja * 0.02;
        } 
        else if (j.equals("Platinum")) {
            if (belanja > 1000000) return belanja * 0.10;
            else return belanja * 0.05;
        }

        return 0;
    }

    public void beli(double jumlah) {
        double cb = cashback(jumlah);

        if (saldo - jumlah < 10000) {
            System.out.println("TRANSAKSI ANDA GAGAL, minimal saldo di rekening 10.000");
            return;
        }

        saldo -= jumlah;
        saldo += cb;

        System.out.println("Pembelian Sudah Berhasil");
        System.out.println("Jenis: " + jenis());
        System.out.printf("Cashback: %.0f\n", cb);
        System.out.printf("Saldo sekarang: %.0f\n", saldo);
    }

    public void topUp(double jumlah) {
        saldo += jumlah;
        System.out.printf("Top up berhasil. Saldo: %.0f\n", saldo);
    }
}