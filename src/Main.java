import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String[] options = {"1: Rock?","2: Paper?","3: Scissors?"};
        String[] correct = {"Rock","Paper","Scissors"};

        System.out.println("******************************");
        System.out.println("Welcome To Rock Paper Scissors");
        System.out.println("******************************");
        while (true) {
            for (String option: options) {
                System.out.println(option);
            }
            int cGuess = random.nextInt(0, 3);

            if (!scanner.hasNextInt()) {
                System.out.println("Please choose 1, 2 or 3");
                scanner.next();
                continue;
            }

            int uGuess = scanner.nextInt() - 1;
            if (uGuess < 0 || uGuess > 2 ) {
                System.out.println("Press 1, 2 or 3!");
                continue;
            }
            else if (cGuess == uGuess) {
                System.out.println("draw!");
            }
            else if ((uGuess == 0 && cGuess == 2)||
                    (uGuess == 1 && cGuess == 0)||
                    (uGuess == 2 && cGuess == 1)) {
                System.out.printf("You played %s\n", correct[uGuess]);
                System.out.printf("I played %s\n", correct[cGuess]);
                System.out.println("Well Done!");
                score += 1;
                System.out.printf("Your score: %d\n", score);
            }
            else {
                System.out.printf("You played %s\n", correct[uGuess]);
                System.out.printf("I played %s\n", correct[cGuess]);
                System.out.println("You lose!");

            }
            char cont;

            while (true) {
                System.out.print("Play again? (Y/N): ");
                cont = scanner.next().toUpperCase().charAt(0);

                if (cont == 'Y' || cont == 'N') {
                    break;
                }

                System.out.println("Choose Y or N!");
            }

            if (cont == 'N') {
                break;
            }
        }
    }
}
