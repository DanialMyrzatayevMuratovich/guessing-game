package org.example;

import java.io.*;
import java.util.Scanner;

public class GameStats {
    private static final String RECORD_FILE = "record.txt";
    private int bestScore;

    public GameStats() {
        loadRecord();
    }

    public int getBestScore() {
        return bestScore;
    }

    public void updateRecord(int score) {
        if (score > 0 && (score < bestScore || bestScore == 0)) {
            bestScore = score;
            saveRecord();
            System.out.println("NEW RECORD! Best score updated to: " + bestScore);
        }
    }

    private void loadRecord() {
        try (Scanner scanner = new Scanner(new File(RECORD_FILE))) {
            if (scanner.hasNextInt()) {
                bestScore = scanner.nextInt();
            } else {
                bestScore = 0;
            }
        } catch (FileNotFoundException e) {
            bestScore = 0;
        }
    }

    private void saveRecord() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RECORD_FILE))) {
            writer.println(bestScore);
        } catch (IOException e) {
            System.out.println("Error saving record: " + e.getMessage());
        }
    }
}