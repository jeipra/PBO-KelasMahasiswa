public class MataKuliah {
    private String kodeMK;
    private String namaMK;
    private int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kodeMK = kode;
        this.namaMK = nama;
        this.sks = sks;
    }

    public String getKodeMK() {
        return kodeMK;
    }

    public String getNamaMK() {
        return namaMK;
    }

    public int getSks() {
        return sks;
    }

    public void infoMK() {
        System.out.println(kodeMK + " - " + namaMK + " (" + sks + " SKS)");
    }
}
