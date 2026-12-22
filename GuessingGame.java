import java.util.*;

class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int score = 0;
        char choice;

        do {
            int num = r.nextInt(100) + 1;
            int attempts = 5;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == num) {
                    System.out.println("Correct Guess!");
                    score++;
                    break;
                } else if (guess > num) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                attempts--;
                System.out.println("Attempts left: " + attempts);
            }

            if (attempts == 0)
                System.out.println("Game Over! Number was " + num);

            System.out.println("Score: " + score);

            System.out.print("Play again? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Final Score: " + score);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
