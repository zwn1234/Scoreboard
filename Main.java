import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner input = new Scanner(new File("Scoreboard.txt"));

        Scoreboard board = new Scoreboard();

        while (input.hasNextLine()) {
            String line = input.nextLine();

            if (line.isEmpty()) {
                continue;
            }

            Scanner txt = new Scanner(line);

            String team1 = txt.next();
            String team2 = txt.next();

            int score1 = 0;
            int score2 = 0;

            boolean team1Turn = true;

            while (txt.hasNextInt()) {
                int points = txt.nextInt();

                if (points == 0) {
                    team1Turn = !team1Turn;
                } 
                else if (team1Turn) {
                    score1 += points;
                } 
                else {
                    score2 += points;
                }
            }
            board.recordGame(team1, team2, score1, score2);
            txt.close();
        }
        input.close();
        board.printResults();
    }
}
