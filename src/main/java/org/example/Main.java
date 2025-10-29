package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameStats stats = new GameStats();
        GuessGame game = new GuessGame(stats);
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n======= Guessing Game Menu =======");
            System.out.println("1. Start New Game");
            System.out.println("2. View Best Score (Record)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        game.startNewGame();
                        break;
                    case 2:
                        int record = stats.getBestScore();
                        if (record == 0) {
                            System.out.println("No record set yet. Play a game to set the first score!");
                        } else {
                            System.out.println("Current BEST SCORE (Fewest Attempts): " + record);
                        }
                        break;
                    case 0:
                        System.out.println("Thanks for playing! Exiting.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 0, 1, or 2.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                choice = -1;
            }
        }
        scanner.close();
    }
}