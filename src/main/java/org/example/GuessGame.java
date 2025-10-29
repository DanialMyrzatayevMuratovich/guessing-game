package org.example;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    private final Random random = new Random();
    private final Scanner scanner = new Scanner(System.in);
    private final GameStats stats;
    private final int MAX_RANGE = 100;

    public GuessGame(GameStats stats) {
        this.stats = stats;
    }

    public void startNewGame() {
        int secretNumber = random.nextInt(MAX_RANGE) + 1;
        int guess = -1;
        int attempts = 0;

        System.out.println("\n--- NEW GAME STARTED ---");
        System.out.println("I've guessed a number between 1 and " + MAX_RANGE + ". Try to guess it!");

        while (guess != secretNumber) {
            attempts++;
            System.out.print("Attempt " + attempts + ": Enter your guess: ");

            try {
                guess = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            if (guess < 1 || guess > MAX_RANGE) {
                System.out.println("Your guess is out of range. Try a number between 1 and " + MAX_RANGE + ".");
            } else if (guess < secretNumber) {
                System.out.println("Too LOW. Try a GREATER number.");
            } else if (guess > secretNumber) {
                System.out.println("Too HIGH. Try a SMALLER number.");
            } else {
                System.out.println("\n*** CONGRATULATIONS! ***");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                stats.updateRecord(attempts);
            }
        }
    }
}