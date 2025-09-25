public class bangunruang {
    double sisi, panjang, lebar, jariJari, alas, tinggi, luas, volum;
    String nama;

    bangunruang(String nama) { this.nama = nama; }

    void hitungKubus() {
        luas  = 6 * sisi * sisi;
        volum = sisi * sisi * sisi;
    }

    void hitungBalok() {
        luas  = 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
        volum = panjang * lebar * tinggi;
    }

    void hitungBola() {
        luas  = 4 * Math.PI * jariJari * jariJari;
        volum = (4.0 / 3.0) * Math.PI * jariJari * jariJari * jariJari;
    }

    void hitungPiramidaPersegi() {
        double sMiring = Math.sqrt(Math.pow(sisi / 2.0, 2) + Math.pow(tinggi, 2));
        double luasAlas = sisi * sisi;
        double luasSamping = 4 * (0.5 * sisi * sMiring);
        luas  = luasAlas + luasSamping;
        volum = (1.0 / 3.0) * luasAlas * tinggi;
    }

    void hitungKerucut() {
        double s = Math.sqrt(jariJari * jariJari + tinggi * tinggi);
        luas  = Math.PI * jariJari * (jariJari + s);
        volum = (1.0 / 3.0) * Math.PI * jariJari * jariJari * tinggi;
    }

    void cetakHasil() {
        System.out.println(nama.toUpperCase());
        System.out.println("Luas permukaan : " + format(luas));
        System.out.println("Volume         : " + format(volum));
        System.out.println(); 
    }

    static String format(double x) {
        return String.format("%.2f", x);
    }

    public static void main(String[] args) {
        bangunruang kubus = new bangunruang("Kubus");
        kubus.sisi = 5;
        kubus.hitungKubus();
        kubus.cetakHasil();

        bangunruang balok = new bangunruang("Balok");
        balok.panjang = 10;
        balok.lebar   = 4;
        balok.tinggi  = 3;
        balok.hitungBalok();
        balok.cetakHasil();

        bangunruang bola = new bangunruang("Bola");
        bola.jariJari = 7;
        bola.hitungBola();
        bola.cetakHasil();

        bangunruang piramida = new bangunruang("Piramida (Alas Persegi)");
        piramida.sisi   = 6;
        piramida.tinggi = 9;
        piramida.hitungPiramidaPersegi();
        piramida.cetakHasil();

        bangunruang kerucut = new bangunruang("Kerucut");
        kerucut.jariJari = 5;
        kerucut.tinggi   = 15;
        kerucut.hitungKerucut();
        kerucut.cetakHasil();
    }
}
