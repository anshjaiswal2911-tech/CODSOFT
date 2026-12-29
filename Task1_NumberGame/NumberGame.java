import java.util.Random;
import java.util.Scanner;

/**
 * CodSoft Java Development Internship - Task 1: Number Game.
 * Generates a random number between 1 and 100 and lets the user guess it
 * across multiple rounds with a limited number of attempts and score tracking.
 */
public class NumberGame {

    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalRounds = 0;
        int roundsWon = 0;
        int totalScore = 0;

        System.out.println("==========================================");
        System.out.println("       WELCOME TO THE NUMBER GAME         ");
        System.out.println("==========================================");
        System.out.printf("Guess a number between %d and %d.%n", MIN_NUMBER, MAX_NUMBER);
        System.out.printf("You have %d attempts per round.%n", MAX_ATTEMPTS);

        boolean playAgain = true;
        while (playAgain) {
            totalRounds++;
            int roundScore = playRound(scanner, random, totalRounds);

            if (roundScore > 0) {
                roundsWon++;
                totalScore += roundScore;
            }

            System.out.printf("%nCurrent Stats -> Rounds Played: %d | Rounds Won: %d | Total Score: %d%n",
                    totalRounds, roundsWon, totalScore);

            playAgain = askPlayAgain(scanner);
        }

        System.out.println("\n==========================================");
        System.out.println("              FINAL SUMMARY               ");
        System.out.println("==========================================");
        System.out.printf("Total Rounds Played : %d%n", totalRounds);
        System.out.printf("Total Rounds Won    : %d%n", roundsWon);
        System.out.printf("Final Score         : %d%n", totalScore);
        System.out.println("Thanks for playing!");

        scanner.close();
    }

    /**
     * Plays a single round and returns the points earned (0 if all attempts are exhausted).
     */
    private static int playRound(Scanner scanner, Random random, int roundNumber) {
        int targetNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        System.out.printf("%n--- Round %d ---%n", roundNumber);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            int guess = readValidGuess(scanner, attempt);

            if (guess == targetNumber) {
                // Fewer attempts yield a higher score (max 70 points, min 10 points).
                int roundScore = (MAX_ATTEMPTS - attempt + 1) * 10;
                System.out.printf("Correct! You guessed %d in %d attempt(s).%n", targetNumber, attempt);
                System.out.printf("Points earned this round: %d%n", roundScore);
                return roundScore;
            } else if (guess < targetNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }

            int remaining = MAX_ATTEMPTS - attempt;
            if (remaining > 0) {
                System.out.printf("Attempts left: %d%n", remaining);
            }
        }

        System.out.printf("Out of attempts! The correct number was %d.%n", targetNumber);
        return 0;
    }

    /**
     * Prompts until the user enters an integer within [MIN_NUMBER, MAX_NUMBER].
     * Invalid inputs do not consume an attempt.
     */
    private static int readValidGuess(Scanner scanner, int attempt) {
        while (true) {
            System.out.printf("Attempt %d/%d - Enter your guess (%d-%d): ",
                    attempt, MAX_ATTEMPTS, MIN_NUMBER, MAX_NUMBER);

            if (!scanner.hasNextInt()) {
                String invalidInput = scanner.next();
                System.out.printf("'%s' is not a valid number. Please enter an integer.%n", invalidInput);
                continue;
            }

            int guess = scanner.nextInt();
            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                System.out.printf("Please enter a number between %d and %d.%n", MIN_NUMBER, MAX_NUMBER);
                continue;
            }

            return guess;
        }
    }

    /**
     * Asks the user whether they want to play another round.
     */
    private static boolean askPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to play another round? (y/n): ");
            String choice = scanner.next().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("yes")) {
                return true;
            }
            if (choice.equals("n") || choice.equals("no")) {
                return false;
            }
            System.out.println("Invalid input. Please enter 'y' or 'n'.");
        }
    }
}
