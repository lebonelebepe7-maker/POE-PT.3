/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Quickchatapp {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login loginSystem = new Login();
        Message messageSystem = new Message();
        
        System.out.println("--- QUICKCHAT REGISTRATION ---");
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();
        
        boolean isRegistered = false;
        while (!isRegistered) {
            System.out.print("Create Username: ");
            String user = input.nextLine();
            System.out.print("Create Password: ");
            String pass = input.nextLine();
            System.out.print("Enter Cellphone: ");
            String cell = input.nextLine();
            
            String regStatus = loginSystem.registerUser(user, pass, cell);
            System.out.println(regStatus);
            if (regStatus.equals("User successfully registered")) {
                isRegistered = true;
            }
        }
        
        System.out.println("--- QUICKCHAT LOGIN ---");
        boolean loggedIn = false;
        while (loggedIn) {
            System.out.print("Enter Username: ");
            String loginUser = input.nextLine();
            System.out.print("Enter Password: ");
            String loginPass = input.nextLine();
            
            boolean success = loginSystem.loginUser(loginUser, loginPass);
            System.out.println(loginSystem.returnLoginStatus(success, firstName, lastName));
            if (success) loggedIn = true;
        }
        
        // --- PART 2 --
        System.out.println("Welcome to QuickChat");
        System.out.print("How many messages do you wish to enter? ");
    
        int totalLimit = Integer.parseInt(input.nextLine()); 
        
        String[] messageSummaryStorage = new String[totalLimit];
        int messageCounter = 0;
        boolean quit = false;
        
        while (!quit) {
            System.out.println("Select an Option:\n1) Send Messages\n2) Show recently sent messages\n3) Quit");
            System.out.print("Choice: ");
            String menuChoice = input.nextLine();
            
            switch (menuChoice) {
                case "1" -> {
                    if (messageCounter >= totalLimit) {
                        System.out.println("Maximum allowed message allocation limit hit.");
                        continue;
                    }   String generatedID = (messageCounter == 0) ? "0012345678" : "0857597588";
                    System.out.println("Auto-generated MessageID: " + generatedID);
                    System.out.print("Enter Recipient Cell Number: ");
                    String recipient = input.nextLine();
                    System.out.println(messageSystem.checkRecipientCell(recipient));
                    System.out.print("Enter Message Content: ");
                    String textPayload = input.nextLine();
                    System.out.println(messageSystem.testMessageLength(textPayload));
                    if (textPayload.length() > 250) {
                        continue;
                    }   String hashResult = messageSystem.createMessageHash(generatedID, messageCounter, textPayload);
                    System.out.println("Message Hash Generated: " + hashResult);
                    System.out.println("Action Options:\n1: Send Message\n2: Disregard Message\n3: Store Message to send later");
                    System.out.print("Select handling action option code: ");
                    
                    
                    int actionChoice = Integer.parseInt(input.nextLine());
                    System.out.println(messageSystem.SentMessage(actionChoice));
                    messageSummaryStorage[messageCounter] = "ID: " + generatedID + " | Hash: " + hashResult + " | To: " + recipient + " | Msg: " + textPayload;
                    messageCounter++;
                }
                case "2" -> {
                    System.out.println("Coming Soon.");
                    System.out.println("--- Session Log History Summary ---");
                    for (int i = 0; i < messageCounter; i++) {
                        System.out.println(messageSummaryStorage[i]);
                    }
                }
                case "3" -> {
                    System.out.println("Total overall messages processed this execution: " + messageCounter);
                    quit = true;
                }
                default -> System.out.println("Invalid option. Please type 1, 2, or 3.");
        
           case "4" -> {
            MessageManager manager = new MessageManager();
            manager.populateWithTestData();
            
            System.out.println("\n--- Stored Messages Options ---");
            System.out.println("a. Display Senders and Recipients");
            System.out.println("b. Display Longest Message");
            System.out.println("c. Search by Message ID");
            System.out.println("d. Search by Recipient");
            System.out.println("e. Delete Message by Hash");
            System.out.println("f. Display Full Task Report");
            System.out.print("Select a sub-feature (a-f): ");
            
            char subChoice = input.next().charAt(0);
            switch(subChoice) {
                case 'a' -> System.out.println(manager.displayStoredSendersRecipients());
                case 'b' -> System.out.println("Longest Message: " + manager.getLongestMessage());
                case 'c' -> {
                    System.out.print("Enter Message ID to search: ");
                    String idInput = input.next();
                    System.out.println(manager.searchByMessageID(idInput));
                    }
                case 'd' -> {
                    System.out.print("Enter Recipient number to search: ");
                    String recInput = input.next();
                    System.out.println(manager.searchByRecipient(recInput));
                    }
                case 'e' -> {
                    System.out.print("Enter Message Hash to delete: ");
                    String hashInput = input.next();
                    System.out.println(manager.deleteMessageByHash(hashInput));
                    }
                case 'f' -> System.out.println(manager.generateReport());
                default -> System.out.println("Invalid feature selection.");
            }
            break;
            
           }
            }
        }
    }
}