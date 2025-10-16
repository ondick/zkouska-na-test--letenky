public class DomaciLetenka extends Letenka{
    private int cisloterminalu;
    public DomaciLetenka(String cisloLetenky, String odletoveMisto, String ciloveMisto, String datumOdletu, int cisloterminalu) {
        super(cisloLetenky, odletoveMisto, ciloveMisto, datumOdletu);
        this.cisloterminalu=cisloterminalu;
    }
    @Override
    public String toString() {
        return "domaci.."+super.toString()+", cislo teminalu: " + cisloterminalu;
    }
}
