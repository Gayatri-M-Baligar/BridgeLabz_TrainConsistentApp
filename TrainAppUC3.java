package com.bridgeLabz.TrainApp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TrainAppUC3 {

    public static void main(String[] args) {

        // UC1
        initializeTrain();

        System.out.println();

        // UC2
        addPassengerBogies();

        System.out.println();

        // UC3
        trackUniqueBogieIds();
    }

    // UC1 - Initialize Train
    public static void initializeTrain() {

        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();

        System.out.println("Train initialized successfully...");
        System.out.println("Initial Bogie Count : " + trainConsist.size());
        System.out.println("Current Train Consist : " + trainConsist);
        System.out.println("System ready for operations...");
    }

    // UC2 - Add Passenger Bogies
    public static void addPassengerBogies() {

        System.out.println("=== UC2 - Add Passenger Bogies to Train ===");

        List<String> passengerBogies = new ArrayList<>();

        // Adding bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println();
        System.out.println("After Adding Bogies:");
        System.out.println("Passenger Bogies : " + passengerBogies);

        // Removing one bogie
        passengerBogies.remove("AC Chair");

        System.out.println();
        System.out.println("After Removing 'AC Chair':");
        System.out.println("Passenger Bogies : " + passengerBogies);

        // Checking whether Sleeper exists
        System.out.println();
        System.out.println("Checking if 'Sleeper' exists:");
        System.out.println("Contains Sleeper? : " + passengerBogies.contains("Sleeper"));

        System.out.println();
        System.out.println("Final Train Passenger Consist:");
        System.out.println(passengerBogies);

        System.out.println();
        System.out.println("UC2 operations completed successfully...");
    }

    // UC3 - Track Unique Bogie IDs
    public static void trackUniqueBogieIds() {

        System.out.println("=== UC3 - Track Unique Bogie IDs ===");

        Set<String> bogieIds = new HashSet<>();

        // Adding bogie IDs
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        System.out.println();
        System.out.println("Bogie IDs after insertion:");
        System.out.println(bogieIds);

        System.out.println();
        System.out.println("Note:");
        System.out.println("Duplicate IDs are automatically ignored by HashSet.");

        System.out.println();
        System.out.println("UC3 operations completed successfully...");
    }
}
