import java.util.Scanner;
import java.util.Random;

public class Task2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("I have picked a number between 1 and 100. Can you guess it?");
        
        boolean playAgain = true;
        int round = 1;
        int totalScore = 0;

        while (playAgain) {
            int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
            int attempts = 0;
            boolean hasGuessed = false;
            int score = 100; // Max points per round

            System.out.println("\n--- Round " + round + " ---");

            while (!hasGuessed) {
                System.out.print("Enter your guess: ");
                
                // Input validation
                if (!sc.hasNextInt()) {
                    System.out.println("❌ Please enter a valid number!");
                    sc.next();
                    continue;
                }
                
                int guess = sc.nextInt();
                attempts++;

                if (guess < 1 || guess > 100) {
                    System.out.println("⚠️ Your guess must be between 1 and 100.");
                } else if (guess < numberToGuess) {
                    System.out.println("📉 Too low! Try again.");
                    score -= 10;
                } else if (guess > numberToGuess) {
                    System.out.println("📈 Too high! Try again.");
                    score -= 10;
                } else {
                    System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");
                    System.out.println("🏆 Points earned this round: " + score);
                    totalScore += score;
                    hasGuessed = true;
                }

                // Ensure score doesn't go below 0
                if (score < 0) score = 0;
            }

            // Ask if player wants another round
            System.out.print("Do you want to play again? (yes/no): ");
            String response = sc.next().toLowerCase();
            if (!response.equals("yes")) {
                playAgain = false;
            } else {
                round++;
            }
        }

        System.out.println("\n✨ Game Over! Your total score: " + totalScore + " points.");
        System.out.println("👋 Thanks for playing! Goodbye.");
        sc.close();
    }
}

