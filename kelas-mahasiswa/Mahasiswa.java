import java.util.ArrayList;

public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> daftarMK;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        daftarMK = new ArrayList<>();
    }

    public void ambilMK(MataKuliah mk) {
        daftarMK.add(mk);
        System.out.println(nama + " mengambil mata kuliah " + mk.getNamaMK());
    }

    public void tampilMK() {
        System.out.println("Mata kuliah yang diambil " + nama + ":");
        for (MataKuliah mk : daftarMK) {
            mk.infoMK();
        }
    }
}
