import java.util.ArrayList;

public class Dosen {
    private String nip;
    private String nama;
    private ArrayList<MataKuliah> matkulAjar;

    public Dosen(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
        matkulAjar = new ArrayList<>();
    }

    public void tambahMataKuliah(MataKuliah mk) {
        matkulAjar.add(mk);
    }

    public void infoDosen() {
        System.out.println("Dosen: " + nama);
        System.out.println("Mengajar:");
        for (MataKuliah mk : matkulAjar) {
            mk.infoMK();
        }
    }
}
