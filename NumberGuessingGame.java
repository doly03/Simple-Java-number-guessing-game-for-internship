import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        boolean playAgain = true;

        System.out.println("🎯 Welcome to the Number Guessing Game!");

        while (playAgain) {
            int numberToGuess = random.nextInt(100) + 1;  // Generates number between 1 and 100
            int attemptsLeft = 5;
            boolean hasGuessedCorrectly = false;

            System.out.println("\n🤖 I'm thinking of a number between 1 and 100. Can you guess it?");
            System.out.println("💡 You have " + attemptsLeft + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Congratulations! You guessed the number correctly!");
                    score++;
                    hasGuessedCorrectly = true;
                    break;
                } else if (userGuess > numberToGuess) {
                    System.out.println("📉 Too high!");
                } else {
                    System.out.println("📈 Too low!");
                }

                if (attemptsLeft > 0) {
                    System.out.println("⏳ Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("❌ No more attempts left. The number was: " + numberToGuess);
                }
            }

            System.out.println("🏆 Your current score: " + score);
            System.out.print("🔁 Do you want to play another round? (yes/no): ");
            String response = scanner.next().toLowerCase();

            if (!response.equals("yes")) {
                playAgain = false;
                System.out.println("👋 Thanks for playing! Final Score: " + score);
            }
        }

        scanner.close();
    }
}
