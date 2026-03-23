/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progassignment;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Student
 */
public class SeriesModel {

    private String SeriesId;
    private String SeriesName;
    private String SeriesAge;
    private String SeriesNumberOfEpisodes;

    // constructor to set values
    public SeriesModel(String id, String name, String age, String episodes) {
        this.SeriesId = id;
        this.SeriesName = name;
        this.SeriesAge = age;
        this.SeriesNumberOfEpisodes = episodes;
    }
  // Getters and Setters
// Getter
    public String getSeriesId() { return SeriesId; }
    public String getSeriesName() { return SeriesName; }
    public String getSeriesAge() { return SeriesAge; }
    public String getSeriesNumberOfEpisodes() { return SeriesNumberOfEpisodes; }

// Setter
    public void setSeriesName(String seriesName) { this.SeriesName = seriesName; }
    public void setSeriesAge(String seriesAge) { this.SeriesAge = seriesAge; }
    public void setSeriesNumberOfEpisodes(String seriesNumberOfEpisodes) { this.SeriesNumberOfEpisodes = seriesNumberOfEpisodes; 


}
    // method to print details
    public void printDetails() {
        System.out.println("SERIES ID: " + SeriesId);
        System.out.println("SERIES NAME: " + SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + SeriesNumberOfEpisodes);
        System.out.println("===================================");
    }
}

// Class with working methods
class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner;

    public Series(Scanner scanner) {
    this.scanner = scanner;
}
    
    // method to capture series
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("***************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        // validate age restriction
        String age;
        
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                   System.out.println("You have entered correct age series");
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        SeriesModel series = new SeriesModel(id, name, age, episodes);
        //Save Data to memory
        seriesList.add(series);
        

        System.out.println("Series processed successfully!!!");
    }

    // method to search series
    public void searchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(id)) {
                System.out.println("===");
                series.printDetails();
                return;
            }
        }
        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    // method to update series
    public void updateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(id)) {
                System.out.print("Enter the new series name: ");
                series.setSeriesName(scanner.nextLine());

                System.out.print("Enter the new age restriction: ");
                series.setSeriesAge(scanner.nextLine());

                System.out.print("Enter the new number of episodes: ");
                series.setSeriesNumberOfEpisodes(scanner.nextLine());

                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("Series not found!");
    }

    // method to delete series
    public void deleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + "? Yes (y) to delete: ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(series);
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                }
                return;
            }
        }
        System.out.println("Series not found!");
    }

    // method to print report
    public void printReport() {
        System.out.println("\n--- Series Report ---");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel series : seriesList) {
                series.printDetails();
            }
        }
    }
    
   // Add series directly (for testing)
    public void captureSeriesForTest(String id, String name, String age, String episodes) {
    SeriesModel series = new SeriesModel(id, name, age, episodes);
    seriesList.add(series);
}

    // Search and return object (for testing)
    public SeriesModel searchSeriesForTest(String id) {
    for (SeriesModel series : seriesList) {
        if (series.getSeriesId().equals(id)) {
            return series;
        }
    }
    return null;
}

    // Update series directly (for testing)

    public boolean updateSeriesForTest(String id, String name, String age, String episodes) {
    for (SeriesModel series : seriesList) {
        if (series.getSeriesId().equals(id)) {
            series.setSeriesName(name);
            series.setSeriesAge(age);
            series.setSeriesNumberOfEpisodes(episodes);
            return true;
        }
    }
    return false;
}

    // Delete series directly (for testing)
    public boolean deleteSeriesForTest(String id) {
    for (SeriesModel series : seriesList) {
        if (series.getSeriesId().equals(id)) {
            seriesList.remove(series);
            return true;
        }
    }
    return false;
}

    // Validate age restriction (for testing)
    public boolean validateAge(String age) {
    boolean isNumber = true;
    for (int i = 0; i < age.length(); i++) {
        if (!Character.isDigit(age.charAt(i))) {
            isNumber = false;
            break;
        }
    }
    if (isNumber) {
        int ageNum = Integer.parseInt(age);
        return (ageNum >= 2 && ageNum <= 18);
    }
    return false;
}
}
