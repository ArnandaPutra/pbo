package lib.projectNanda;

public class MejaBilliard {

    protected String jenisMeja;
    protected double tarifPerJam;

    public MejaBilliard(String jenisMeja, double tarifPerJam) {
        this.jenisMeja = jenisMeja;
        this.tarifPerJam = tarifPerJam;
    }

    public String getJenisMeja() {
        return jenisMeja;
    }

    public double getTarifPerJam() {
        return tarifPerJam;
    }
}
