public class Main {
    public static void main(String[] args) {
        MataKuliah pbo = new MataKuliah("IF101", "Pemrograman Berorientasi Objek", 3);
        MataKuliah basdat = new MataKuliah("IF102", "Basis Data", 3);

        Mahasiswa mhs = new Mahasiswa("5025241000", "Andi");
        Dosen dosen = new Dosen("1234567890", "Pak Fajar");

        dosen.tambahMataKuliah(pbo);
        dosen.tambahMataKuliah(basdat);

        mhs.ambilMK(pbo);
        mhs.ambilMK(basdat);

        System.out.println();
        dosen.infoDosen();
        System.out.println();
        mhs.tampilMK();
    }
}
