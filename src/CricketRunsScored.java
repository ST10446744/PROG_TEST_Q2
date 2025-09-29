public class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsmanName, String stadiumName, int totalRuns) {
        super(batsmanName, stadiumName, totalRuns);
    }

    public void printReport() {
        System.out.println("Batsman Name: " + getBatsman());
        System.out.println("Stadium Name: " + getStadium());
        System.out.println("Total Runs Scored: " + getRunsScored());
        System.out.println("--------------------------------------");
    }
}


