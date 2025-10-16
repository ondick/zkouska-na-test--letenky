public class Letenka {
    private String cisloLetenky;
    private String odletoveMisto;
    private String ciloveMisto;
    private String datumOdletu;

    public Letenka(String cisloLetenky, String odletoveMisto, String ciloveMisto, String datumOdletu) {
        this.cisloLetenky = cisloLetenky;
        this.odletoveMisto = odletoveMisto;
        this.ciloveMisto = ciloveMisto;
        this.datumOdletu = datumOdletu;
    }

    public String getCisloLetenky() {
        return cisloLetenky;
    }

    public String getOdletoveMisto() {
        return odletoveMisto;
    }

    public String getCiloveMisto() {
        return ciloveMisto;
    }

    public String getDatumOdletu() {
        return datumOdletu;
    }

    public void setCisloLetenky(String cisloLetenky) {
        this.cisloLetenky = cisloLetenky;
    }

    public void setOdletoveMisto(String odletoveMisto) {
        this.odletoveMisto = odletoveMisto;
    }

    public void setCiloveMisto(String ciloveMisto) {
        this.ciloveMisto = ciloveMisto;
    }

    public void setDatumOdletu(String datumOdletu) {
        this.datumOdletu = datumOdletu;
    }

    @Override
    public String toString() {
        return "Cislo letenky: "+cisloLetenky+", odletove misto: "+odletoveMisto+", cilove misto: "+ciloveMisto+", datum odletu: "+datumOdletu;
    }
}
