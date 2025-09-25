public class karyawan {
    String nama;
    int usia;
    String divisi;
    String nik;
    int tahunKerja;

    public karyawan(String nama, int usia, String divisi, String nik, int tahunKerja) {
        this.nama = nama;
        this.usia = usia;
        this.divisi = divisi;
        this.nik = nik;
        this.tahunKerja = tahunKerja;
    }

    void kerjakan(String aktivitas) {
        System.out.println(aktivitas);
    }

    public static void main(String[] args) {
        karyawan alan    = new karyawan("Alan",    26, "inventory", "025101", 7);
        karyawan bobby   = new karyawan("Bobby",   25, "keuangan",  "025102", 5);
        karyawan chronie = new karyawan("Chronie", 27, "IT",        "025103", 6);

        System.out.println("Hai!nama saya Alan, saya berusia 26 tahun, divisi inventory dan nik saya 025101");
        System.out.println("Hai!nama saya Bobby, saya berusia 25 tahun, divisi keuangan dan nik saya 025102");
        System.out.println("Hai!nama saya Chronie, saya berusia 27 tahun, divisi IT dan nik saya 025103");
        System.out.println(); 


        alan.kerjakan("Alan sedang mengerjakan proyek penataan inventory");
        bobby.kerjakan("bobby sedang mengerjakan merancang anggaran pembelian");
        chronie.kerjakan("Chronie sedang mengupgrade sistem jaringan perusahaan");
        System.out.println(); 


        System.out.println("sebelum naik jabatan alan sudah bekerja selama 7 tahun, dan Bobby sudah bekerja 5 tahun");

        alan.tahunKerja = 8; 
        System.out.println("Alan baru saja mendapatkan promosi karena sudah bekerja 8 tahun! selamat atas jabatan baru!");

        System.out.println("setelah menepati jabatan baru -alan sudah bekerja selama 8 tahun , bob baru bekerja 5 tahun");
        System.out.println(); 
    }
}
