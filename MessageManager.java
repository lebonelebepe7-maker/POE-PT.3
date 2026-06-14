/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

/**
 *
 * @author Student
 */
class MessageManager {
    
// Parallel arrays 
    private final String[] sentMessages;
    private final String[] disregardedMessages;
    private final String[] storedMessages;
    private final String[] messageHashes;
    private final String[] messageIDs;
    private final String[] recipients; // Parallel array to match messages to phone numbers
    
    private int currentSize = 0;
    private final int MAX_CAPACITY = 100;

    public MessageManager() {
        // Initializing arrays
        sentMessages = new String[MAX_CAPACITY];
        disregardedMessages = new String[MAX_CAPACITY];
        storedMessages = new String[MAX_CAPACITY];
        messageHashes = new String[MAX_CAPACITY];
        messageIDs = new String[MAX_CAPACITY];
        recipients = new String[MAX_CAPACITY];
    }

    // Method to add data to the parallel arrays 
    public void addMessage(String recipient, String message, String flag, String hash, String id) {
        if (currentSize >= MAX_CAPACITY) return;

        recipients[currentSize] = recipient;
        messageHashes[currentSize] = hash;
        messageIDs[currentSize] = id;

        if (flag.equalsIgnoreCase("Sent")) {
            sentMessages[currentSize] = message;
        } else if (flag.equalsIgnoreCase("Disregard")) {
            disregardedMessages[currentSize] = message;
        } else if (flag.equalsIgnoreCase("Stored")) {
            storedMessages[currentSize] = message;
        }
        
        currentSize++;
    }

    // 2a. Display sender and recipient of all stored messages
    public String displayStoredSendersRecipients() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < currentSize; i++) {
            if (storedMessages[i] != null) {
                sb.append("Recipient: ").append(recipients[i]).append("\n");
            }
        }
        return sb.toString();
    }

    // 2b. Display the longest stored message
    public String getLongestMessage() {
        String longest = "";
        for (int i = 0; i < currentSize; i++) {
            String currentMsg = (storedMessages[i] != null) ? storedMessages[i] : 
                               (sentMessages[i] != null) ? sentMessages[i] : disregardedMessages[i];
            
            if (currentMsg != null && currentMsg.length() > longest.length()) {
                longest = currentMsg;
            }
        }
        return longest;
    }

    // 2c. Search for a message ID and display corresponding recipient and message
    public String searchByMessageID(String id) {
        for (int i = 0; i < currentSize; i++) {
            if (messageIDs[i] != null && messageIDs[i].equals(id)) {
                String msg = (storedMessages[i] != null) ? storedMessages[i] : sentMessages[i];
                return "Recipient: " + recipients[i] + "\nMessage: " + msg;
            }
        }
        return "Message ID not found.";
    }

    // 2d. Search for all the messages stored for a particular recipient
    public String searchByRecipient(String recipient) {
        StringBuilder results = new StringBuilder();
        for (int i = 0; i < currentSize; i++) {
            if (recipients[i] != null && recipients[i].equals(recipient)) {
                String msg = (storedMessages[i] != null) ? storedMessages[i] : sentMessages[i];
                if (msg != null) {
                    results.append(msg).append(" ");
                }
            }
        }
        return results.toString().trim();
    }

    // 2e. Delete a message using the message hash
    public String deleteMessageByHash(String hash) {
        for (int i = 0; i < currentSize; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {
                String targetMessage = (storedMessages[i] != null) ? storedMessages[i] : sentMessages[i];
                
                // Clear the indices completely across all matching parallel items
                sentMessages[i] = null;
                storedMessages[i] = null;
                disregardedMessages[i] = null;
                messageHashes[i] = null;
                messageIDs[i] = null;
                recipients[i] = null;
                
                return "Message: \"" + targetMessage + "\" successfully deleted.";
            }
        }
        return "Hash not found.";
    }

    // 2f. Display a report that lists the full details of all sent messages
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        for (int i = 0; i < currentSize; i++) {
            if (sentMessages[i] != null) {
                report.append("HASH: ").append(messageHashes[i])
                      .append(" | RECIPIENT: ").append(recipients[i])
                      .append(" | MESSAGE: ").append(sentMessages[i]).append("\n");
            }
        }
        return report.toString();
    }
    
    // Helper loading loop method to inject assignment test data directly
    public void populateWithTestData() {
        addMessage("+27834557896", "Did you get the cake?", "Sent", "HASH1", "ID1");
        addMessage("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "HASH2", "ID2");
        addMessage("+27834484567", "Yohoooo, I am at your gate.", "Disregard", "HASH3", "ID3");
        addMessage("0838884567", "It is dinner time !", "Sent", "HASH4", "0838884567");
        addMessage("+27838884567", "Ok, I am leaving without you.", "Stored", "HASH5", "ID5");
    }
}


