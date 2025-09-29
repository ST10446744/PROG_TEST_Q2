public abstract class Cricket implements ICricket {

    protected String batsmanName;
    protected String stadiumName;
    protected int totalRuns;

    public Cricket(String batsmanName, String stadiumName, int totalRuns) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.totalRuns = totalRuns;
    }

    @Override
    public String getBatsman() { return batsmanName; }

    @Override
    public String getStadium() { return stadiumName; }

    @Override
    public String getRunsScored() { return Integer.toString(totalRuns); }
}


