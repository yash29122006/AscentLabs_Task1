import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int target = new Random().nextInt(100) + 1, attempts = 0;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Guess a number from 1 to 100.");
            while (true) {
                System.out.print("Your guess: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Enter a whole number.");
                    sc.next();
                    continue;
                }
                int guess = sc.nextInt();
                if (guess < 1 || guess > 100) {
                    System.out.println("Choose 1-100.");
                    continue;
                }
                attempts++;
                if (guess < target)
                    if(Math.abs(guess - target) <= 20){
                        System.out.println("Low!");
                    } else {
                        System.out.println("Too low!");
                    }
                else if (guess > target)
                    if(Math.abs(guess - target) <= 20){
                        System.out.println("High!");
                    } else {
                        System.out.println("Too High!");
                    }
                else {
                    System.out.println("Correct! Attempts: " + attempts);
                    break;
                }
            }
        }
    }
}
