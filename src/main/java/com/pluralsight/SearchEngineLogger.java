package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngineLogger {
    public static void logAction(String action) {
    String logFile = "logs.txt";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String timestamp = LocalDateTime.now().format(formatter);

    try (PrintWriter writer = new PrintWriter(new FileWriter(logFile, true))) {
        writer.println(timestamp + " - " + action);
    } catch (IOException e) {
        System.out.println("Error writing to log file.");
    }
}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        logAction("Application launched");
        System.out.println("Enter a search term: ");
        String coding = scanner.nextLine();
        logAction("User Searched for: \"" + coding + "\"");
        System.out.println("Searching for \\\"\" + coding + \"\\\"...");
        logAction("Application Exited");
        System.out.println("Exit");
    }
}
