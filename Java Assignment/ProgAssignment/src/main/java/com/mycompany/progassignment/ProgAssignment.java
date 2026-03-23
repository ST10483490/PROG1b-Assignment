/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progassignment;

import java.util.Scanner;

public class ProgAssignment {
public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in);
        Series seriesApp = new Series(scanner);

        int choice = 0;
        do {
            System.out.println("\nLATEST SERIES - 2025");
            System.out.println("******************************");
            System.out.println("1: Capture a new series");
            System.out.println("2: Capture a kids series");
            System.out.println("3: Search for a series");
            System.out.println("4: Update a series");
            System.out.println("5: Delete a series");
            System.out.println("6: Print series report - 2025");
            System.out.println("7: Exit Application");
            System.out.print("Enter your choice: ");

            // validate numeric input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 7.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    seriesApp.CaptureSeries();
                    break;
                case 2:
                    System.out.println("CAPTURE A NEW KIDS SERIES");
                    System.out.println("***************************");

                    System.out.print("Enter the series id: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter the series name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter the age restriction (must be 13 or below): ");
                    String age = scanner.nextLine();

                    System.out.print("Enter the number of episodes: ");
                    String episodes = scanner.nextLine();

                    System.out.print("Enter parental guidance info: ");
                    String guidance = scanner.nextLine();

                    KidsSeries kidsSeries = new KidsSeries(id, name, age, episodes, guidance);
                    // Save kids series into the same list
                    seriesApp.captureSeriesForTest(id, name, age, episodes);
                    System.out.println("Kids series processed successfully!");
                    kidsSeries.printDetails();
                    break;
                case 3:
                    seriesApp.searchSeries();
                    break;
                case 4:
                    seriesApp.updateSeries();
                    break;
                case 5:
                    seriesApp.deleteSeries();
                    break;
                case 6:
                    seriesApp.printReport();
                    break;
                case 7:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);

        scanner.close();
    }
}