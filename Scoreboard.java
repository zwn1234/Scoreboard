public class Scoreboard {
    private String[] teams = {
        "Red", "Orange", "Yellow", "Green",
        "Blue", "Indigo", "Violet"
    };
    private int[] wins = new int[7];
    private int ties = 0;

    public void recordGame(String team1, String team2,
                           int score1, int score2) {

        if (score1 > score2) {
            addWin(team1);
        } 
        else if (score2 > score1) {
            addWin(team2);
        } 
        else {
            ties++;
        }
    }
    private void addWin(String team) {
        for (int i = 0; i < teams.length; i++) {
            if (teams[i].equals(team)) {
                wins[i]++;
            }
        }
    }
    public void printResults() {
        int mostWins = 0;
        for (int i = 0; i < wins.length; i++) {
            System.out.println(teams[i] + ": " + wins[i]);

            if (wins[i] > mostWins) {
                mostWins = wins[i];
            }
        }
        System.out.println("\nMost wins: " + mostWins);
        for (int i = 0; i < wins.length; i++) {
            if (wins[i] == mostWins) {
                System.out.println("Winning team: " + teams[i]);
            }
        }
        System.out.println("Total ties: " + ties);
    }
}

