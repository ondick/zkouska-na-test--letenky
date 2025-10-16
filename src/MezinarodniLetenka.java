public class MezinarodniLetenka extends Letenka{
    private String zemePristani;

    public MezinarodniLetenka(String cisloLetenky, String odletoveMisto, String ciloveMisto, String datumOdletu, String zemePristani) {
        super(cisloLetenky, odletoveMisto, ciloveMisto, datumOdletu);
        this.zemePristani=zemePristani;
    }

    @Override
    public String toString() {
        return "Mezinarodni.."+super.toString()+", zeme pristani: " + zemePristani;
    }
}
