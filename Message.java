/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

/**
 *
 * @author Student
 */
public class Message {
    
public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }
    
    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.startsWith("+") && cellNumber.length() <= 15) {
            return "Cell phone number successfully captured.";
        }
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }
    
    public String createMessageHash(String messageID, int messageNumber, String messageText) {
        if (messageID == null || messageID.length() < 2 || messageText == null || messageText.trim().isEmpty()) {
            return "00:0:ERROR";
        }
        
        // Extract first 2 digits of Message ID
        String firstTwoId = messageID.substring(0, 2);
        
        // Extract first and last words
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z]", "");
        String lastWord = words[words.length - 1].replaceAll("[^a-zA-Z]", "");
        
        String combinedWords = (firstWord + lastWord).toUpperCase();
        
        return firstTwoId + ":" + messageNumber + ":" + combinedWords;
    }
    
    public String SentMessage(int choice) {
    return switch (choice) {
        case 1 -> "Message successfully sent.";
        case 2 -> "Press 0 to delete the message.";
        case 3 -> "Message successfully stored.";
        default -> "Invalid selection.";
    };
    }
    
    public String testMessageLength(String messageText) {
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int exceededBy = messageText.length() - 250;
            return "Message exceeds 250 characters by " + exceededBy + "; please reduce the size.";
        }
    }
    
    // Part 2 Research requirement: Storing layout structures in JSON format string
    public String storeMessageInJSON(String msgID, String hash, String recipient, String text) {
        return "{\n" +
               "  \"messageID\": \"" + msgID + "\",\n" +
               "  \"messageHash\": \"" + hash + "\",\n" +
               "  \"recipient\": \"" + recipient + "\",\n" +
               "  \"messagePayload\": \"" + text + "\"\n" +
               "}";
    }
}

