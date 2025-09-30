package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        DateTimeFormatter formatter;
        String fullName = nameFormatter();
        System.out.println("What date will you be coming (MM/dd/yyyy):");
        String preFormat = scanner.nextLine();
        formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate formattedDate = LocalDate.parse(preFormat, formatter);
        System.out.println("How many tickets would you like?");
        int tickets = Integer.parseInt(scanner.nextLine());

        System.out.println(tickets + " ticket reserved for " + formattedDate + " under " + fullName);
    }
    public static String nameFormatter() {
        System.out.println("Please enter your name");
        String name = scanner.nextLine();
        String preTrim = name.trim();

        String[] testName = preTrim.split("\\s+");

        //note to self: need to dissect if passing array value from method
        if (testName.length == 2) {
            String first = testName[0];
            String last = testName[1];
            return (last + ", " + first);
        } else {
            String first = testName[0];
            return first;
        }
    }
}
