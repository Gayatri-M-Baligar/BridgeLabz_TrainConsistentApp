package com.bridgeLabz.TrainApp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class TrainAppUC5 {

    public static void main(String[] args) {

        // UC1
        initializeTrain();
        System.out.println();

        // UC2
        addPassengerBogies();
        System.out.println();

        // UC3
        trackUniqueBogieIds();
        System.out.println();

        // UC4
        maintainOrderedBogieIds();
        System.out.println();

        // UC5
        preserveInsertionOrder();
    }

    // UC1 - Initialize Train
    public static void initializeTrain() {

        System.out.println("=== Train Consist Management App ===");

        // Empty list for train consist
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

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("After Adding Bogies:");
        System.out.println(passengerBogies);

        // Remove one bogie
        passengerBogies.remove("AC Chair");

        System.out.println("After Removing AC Chair:");
        System.out.println(passengerBogies);

        // Check whether Sleeper exists
        System.out.println("Contains Sleeper? : " + passengerBogies.contains("Sleeper"));

        System.out.println("Final Passenger Bogies:");
        System.out.println(passengerBogies);
    }

    // UC3 - Track Unique Bogie IDs
    public static void trackUniqueBogieIds() {

        System.out.println("=== UC3 - Track Unique Bogie IDs ===");

        // HashSet stores only unique values
        Set<String> bogieIds = new HashSet<>();

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101");
        bogieIds.add("BG102");

        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIds);

        System.out.println("Duplicate IDs are ignored.");
    }

    // UC4 - Maintain Ordered Bogie IDs
    public static void maintainOrderedBogieIds() {

        System.out.println("=== UC4 - Maintain Ordered Bogie IDs ===");

        // TreeSet keeps elements in sorted order
        SortedSet<String> bogieIds = new TreeSet<>();

        bogieIds.add("BG105");
        bogieIds.add("BG102");
        bogieIds.add("BG104");
        bogieIds.add("BG101");
        bogieIds.add("BG103");

        System.out.println("Sorted Bogie IDs:");
        System.out.println(bogieIds);

        System.out.println("First Bogie : " + bogieIds.first());
        System.out.println("Last Bogie : " + bogieIds.last());
    }

    // UC5 - Preserve Insertion Order of Bogies
    public static void preserveInsertionOrder() {

        System.out.println("=== UC5 - Preserve Insertion Order of Bogies ===");

        // LinkedHashSet keeps insertion order and removes duplicates
        LinkedHashSet<String> trainBogies = new LinkedHashSet<>();

        // Adding bogies
        trainBogies.add("Engine");
        trainBogies.add("Sleeper");
        trainBogies.add("AC Chair");
        trainBogies.add("Guard");

        // Duplicate entries
        trainBogies.add("Sleeper");
        trainBogies.add("Guard");

        System.out.println("Train Formation:");
        System.out.println(trainBogies);

        System.out.println("Duplicate bogies are ignored.");
        System.out.println("Insertion order is maintained.");

        System.out.println("UC5 completed successfully...");
    }
}
