import java.util.Scanner;
import java.util.Random;

public class GuessMyNumber {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        int secret = random.nextInt(100) + 1;

        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Try to guess it! You have 3 attempts.");

        int attempts = 0;
        boolean guessedCorrectly = false;

       
        while (attempts < 3 && !guessedCorrectly) {
            System.out.print("Enter your guess: ");

           
            if (!in.hasNextInt()) {
                System.err.println(" That’s not a number. Try again.");
                in.next(); 
                continue;  
            }

            int guess = in.nextInt();
            attempts++;

            
            if (guess == secret) {
                System.out.println(" Correct! You guessed the number in " + attempts + " tries.");
                guessedCorrectly = true;
            } else if (guess < secret) {
                System.out.println(" Too low");
            } else {
                System.out.println(" Too high");
            }

            
            if (!guessedCorrectly && attempts < 3) {
                System.out.println("You have " + (3 - attempts) + " attempts left.");
            }
        }

        
        if (!guessedCorrectly) {
            System.out.println(" Out of attempts! The number was: " + secret);
        }

        in.close();
    }
}
