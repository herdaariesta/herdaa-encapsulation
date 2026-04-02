public class Main {
    public static void main(String[] args) {

        Pelanggan p = new Pelanggan("Stella", "5612345678", 1500000, "1234");

        // pembelian
        if (p.cekPIN("1234")) {
            p.beli(1200000);
        }

        // top up
        if (p.cekPIN("1234")) {
            p.topUp(500000);
        }

        // simulasi salah PIN
        p.cekPIN("1111");
        p.cekPIN("2222");
        p.cekPIN("3333");
    }
}