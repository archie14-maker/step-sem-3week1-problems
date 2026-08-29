import java.util.*;

public class Day1_RockPaperScissors {
    static String playRound(String playerMove, String computerMove) {
        if (playerMove.equals(computerMove)) return "Draw";
        if ((playerMove.equals("Rock") && computerMove.equals("Scissors")) ||
            (playerMove.equals("Paper") && computerMove.equals("Rock")) ||
            (playerMove.equals("Scissors") && computerMove.equals("Paper"))) {
            return "Player Wins";
        }
        return "Computer Wins";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] moves = {"Rock", "Paper", "Scissors"};
        Random random = new Random();

        int wins = 0, losses = 0, draws = 0;
        String[][] table = new String[5][3];

        for (int i = 0; i < 5; i++) {
            System.out.print("Round " + (i + 1) + " - Enter Rock, Paper or Scissors: ");
            String player = sc.next();
            player = player.substring(0, 1).toUpperCase() + player.substring(1).toLowerCase();

            while (!player.equals("Rock") && !player.equals("Paper") && !player.equals("Scissors")) {
                System.out.print("Invalid move. Enter Rock, Paper or Scissors: ");
                player = sc.next();
                player = player.substring(0, 1).toUpperCase() + player.substring(1).toLowerCase();
            }

            String computer = moves[random.nextInt(3)];
            String result = playRound(player, computer);

            table[i][0] = player;
            table[i][1] = computer;
            table[i][2] = result;

            if (result.equals("Player Wins")) wins++;
            else if (result.equals("Computer Wins")) losses++;
            else draws++;

            System.out.println("Computer: " + computer + " | " + result);
        }

        System.out.println("\nRound | Player Move | Computer Move | Result");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + "     | " + table[i][0] + "       | " +
                    table[i][1] + "        | " + table[i][2]);
        }

        double winPercentage = wins * 100.0 / 5;
        System.out.println("\nWins: " + wins);
        System.out.println("Losses: " + losses);
        System.out.println("Draws: " + draws);
        System.out.printf("Win Percentage: %.1f%%%n", winPercentage);

        sc.close();
    }
}
