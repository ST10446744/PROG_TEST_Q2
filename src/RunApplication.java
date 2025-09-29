
import java.util.Scanner;

public class RunApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of entries: ");
        int n = input.nextInt();
        input.nextLine(); // consume newline

        CricketRunsScored[] records = new CricketRunsScored[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEntry " + (i + 1) + ":");
            System.out.print("Enter Batsman Name: ");
            String batsman = input.nextLine();
            System.out.print("Enter Stadium Name: ");
            String stadium = input.nextLine();
            System.out.print("Enter Total Runs Scored: ");
            int runs = input.nextInt();
            input.nextLine(); // consume newline
            records[i] = new CricketRunsScored(batsman, stadium, runs);
        }

        System.out.println("\n========== CRICKET RUNS REPORT ==========\n");
        for (int i = 0; i < n; i++) {
            records[i].printReport();
        }

        input.close();
    }
}
