/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.quickchatapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class MessageManagerIT {

    @Test
    public void testSentMessagesArrayPopulation() {
        MessageManager manager = new MessageManager();
        manager.populateWithTestData();
        
        String report = manager.generateReport();
        assertTrue(report.contains("Did you get the cake?"));
        assertTrue(report.contains("It is dinner time !"));
    }

    @Test
    public void testDisplayLongestMessage() {
        MessageManager manager = new MessageManager();
        manager.populateWithTestData();
        
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, manager.getLongestMessage());
    }

    @Test
    public void testSearchByMessageID() {
        MessageManager manager = new MessageManager();
        manager.populateWithTestData();
        
        String expected = "It is dinner time !";
        assertEquals(expected, manager.searchByMessageID("0838884567"));
    }

    @Test
    public void testSearchByRecipient() {
        MessageManager manager = new MessageManager();
        manager.populateWithTestData();
        
        String result = manager.searchByRecipient("+27838884567");
        assertTrue(result.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }

    @Test
    public void testDeleteMessageByHash() {
        MessageManager manager = new MessageManager();
        manager.populateWithTestData();
        
        String expectedResponse = "Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.";
        assertEquals(expectedResponse, manager.deleteMessageByHash("HASH2"));
    }
}