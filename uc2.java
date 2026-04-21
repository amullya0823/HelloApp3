import java.util.Random;

public class uc2 {
    public static void main(String[] args) {

        Random rand = new Random();

        // 0 = User starts, 1 = Computer starts
        int toss = rand.nextInt(2);

        char userSymbol, computerSymbol;
        String currentPlayer;

        if (toss == 0) {
            userSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "User";
        } else {
            userSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = "Computer";
        }

        System.out.println("Toss Result:");
        System.out.println("User Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }
}