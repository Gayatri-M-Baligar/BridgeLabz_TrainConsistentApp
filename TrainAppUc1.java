package com.bridgeLabz.TrainApp;
import java.util.ArrayList;
import java.util.List;

public class TrainAppUc1 {

    public static void main(String[] args) {

        // UC1 - Initialize Train and Display Consist Summary
        initializeTrain();
    }

    public static void initializeTrain() {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // Empty list to store bogies
        List<String> trainConsist = new ArrayList<>();

        System.out.println("Train initialized successfully...");
        System.out.println("Initial Bogie Count : " + trainConsist.size());
        System.out.println("Current Train Consist : " + trainConsist);
        System.out.println("System ready for operations...");
    }
}