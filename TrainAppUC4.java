package com.bridgeLabz.TrainApp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class TrainAppUC4 {

    public static void main(String[] args) {

        // UC1 - Initialize train
        initializeTrain();
        System.out.println();

        // UC2 - Add passenger bogies
        addPassengerBogies();
        System.out.println();

        // UC3 - Store unique bogie IDs
        trackUniqueBogieIds();
        System.out.println();

        // UC4 - Display bogie IDs in sorted order
        maintainOrderedBogieIds();
    }

    // UC1 - Initialize Train and Display Summary
    public static void initializeTrain() {

        System.out.println("=== Train Consist Management App ===");

        // Empty list for storing train bogies
        List<String> trainConsist = new ArrayList<>();

        System.out.println("Train initialized successfully...");
        System.out.println("Initial Bogie Count : " + trainConsist.size());
        System.out.println("Current Train Consist : " + trainConsist);
        System.out.println("System ready for operations...");
    }

    // UC2 - Add Passenger Bogies
    public static void addPassengerBogies() {

        System.out.println("=== UC2 - Add Passenger Bogies ===");

        // List to store passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // Adding bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("After Adding Bogies:");
        System.out.println(passengerBogies);

        // Remove one bogie
        passengerBogies.remove("AC Chair");

        System.out.println("After Removing AC Chair:");
        System.out.println(passengerBogies);

        // Check if Sleeper exists
        System.out.println("Contains Sleeper? : " + passengerBogies.contains("Sleeper"));

        System.out.println("Final Passenger Bogies:");
        System.out.println(passengerBogies);
    }

    // UC3 - Track Unique Bogie IDs
    public static void trackUniqueBogieIds() {

        System.out.println("=== UC3 - Track Unique Bogie IDs ===");

        // HashSet removes duplicate values automatically
        Set<String> bogieIds = new HashSet<>();

        // Adding bogie IDs
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // Duplicate
        bogieIds.add("BG102"); // Duplicate

        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIds);

        System.out.println("Duplicate IDs are ignored.");
    }

    // UC4 - Maintain Ordered Bogie IDs
    public static void maintainOrderedBogieIds() {

        System.out.println("=== UC4 - Maintain Ordered Bogie IDs ===");

        // TreeSet stores unique values in sorted order
        SortedSet<String> bogieIds = new TreeSet<>();

        // Adding bogie IDs
        bogieIds.add("BG105");
        bogieIds.add("BG102");
        bogieIds.add("BG104");
        bogieIds.add("BG101");
        bogieIds.add("BG103");

        System.out.println("Sorted Bogie IDs:");
        System.out.println(bogieIds);

        // Display first and last bogie
        System.out.println("First Bogie : " + bogieIds.first());
        System.out.println("Last Bogie : " + bogieIds.last());

        System.out.println("UC4 completed successfully...");
    }
}