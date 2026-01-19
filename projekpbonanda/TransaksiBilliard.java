package lib.projectNanda;

public class TransaksiBilliard extends MejaBilliard {

    private String nama;
    private int umur;
    private double durasi;

    public TransaksiBilliard(String nama, int umur, double durasi,
                             String jenisMeja, double tarifPerJam) {
        super(jenisMeja, tarifPerJam);
        this.nama = nama;
        this.umur = umur;
        this.durasi = durasi;
    }

    public double hitungTotalBiaya() {
        return durasi * tarifPerJam;
    }

    public String getRingkasan() {
        return
            "===== RINGKASAN TRANSAKSI =====\n" +
            "Nama   : " + nama + "\n" +
            "Umur   : " + umur + " tahun\n" +
            "Meja   : " + jenisMeja + "\n" +
            "Tarif  : Rp " + tarifPerJam + " / jam\n" +
            "Durasi : " + durasi + " jam\n" +
            "------------------------------\n" +
            "Total  : Rp " + hitungTotalBiaya();
    }
}
