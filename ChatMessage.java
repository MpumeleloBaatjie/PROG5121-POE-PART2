/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author baatj
 */
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;






class ChatMessage {
 
    // Lists to store all sent message details //
    static ArrayList<String> messageIDs = new ArrayList<>();
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> recipients = new ArrayList<>();
    static ArrayList<String> messages = new ArrayList<>();
 
    // Tracks how many messages have been sent //
    static int numMessagesSent = 0;
 
    // Each message has these four details //
    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;
 
    // Constructor: sets up a new ChatMessage with recipient and text //
    public ChatMessage(String recipient, String messageText) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.messageText = messageText;
        // Hash is created after ID is set //
        this.messageHash = createMessageHash();
    }
 
    // Builds a random 10-digit message ID using a loop //
    private String generateMessageID() {
        Random rand = new Random();
        String id = "";
        for (int i = 0; i < 10; i++) {
            id = id + rand.nextInt(10);
        }
        return id;
    }
 
    // Returns true if message ID is 10 characters or less //
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }
 
    // Checks recipient number is max 10 chars and has international code (+) //
    public String checkRecipientCell() {
        if (recipient.length() <= 12 && recipient.startsWith("+")) {//10->12//
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
 
    // Creates the message hash using ID, message count, first and last word //
    public String createMessageHash() {
        // First two digits of the message ID //
        String firstTwo = messageID.substring(0, 2);
 
        // Current number of messages sent //
        int msgNumber = numMessagesSent;
 
        // Split message into words to get first and last //
        String trimmed = messageText.trim();
        String[] words = trimmed.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
 
        // Build hash and convert to all caps //
        String hash = firstTwo + ":" + msgNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }
 
    // Lets user choose to send, delete or store the ChatMessage //
    public String SentMessage(Scanner sc) {
        System.out.println("\nWhat would you like to do with this message?");
        System.out.println("->1. Send Message");
        System.out.println("->2. Disregard Message");
        System.out.println("->3. Store Message to send later\n___________________________");
        System.out.print("Choose an option (1-3): ");
 
        String option = sc.nextLine();
 
        if (option.equals("1")) {
            // Save message to all lists and increase sent count //
            numMessagesSent++;
            messageIDs.add(messageID);
            messageHashes.add(messageHash);
            recipients.add(recipient);
            messages.add(messageText);
            return "Message successfully sent.";
 
        } else if (option.equals("2")) {
            // If the user chose to delete the message //
            return "Press 0 to delete the message.";
 
        } else if (option.equals("3")) {
            // User chose to store the message for later //
            return "Message successfully stored.";
 
        } else {
            return "Invalid option selected.";
        }
    }
 
    // Loops through all sent messages and returns them as one string //
    public static String printMessages() {
        // Nothing to show if no messages were sent //
        if (messageIDs.size() == 0) {
            return "No messages sent yet.";
        }
 
        String result = "\n--- All Sent Messages ---\n";
 
        // Loop through each sent ChatMessage and add its details //
        for (int i = 0; i < messageIDs.size(); i++) {
            result = result + "\nMessage ID: " + messageIDs.get(i);
            result = result + "\nMessage Hash: " + messageHashes.get(i);
            result = result + "\nRecipient: " + recipients.get(i);
            result = result + "\nMessage: " + messages.get(i);
            result = result + "\n-------------------------";
        }
        return result;
    }
 
    // Returns the total number of messages sent this session //
    public static int returnTotalMessages() {
        return numMessagesSent;
    }
 
    // Getters so other classes can read ChatMessage details //
    public String getMessageID() {
        return messageID;
    }
 
    public String getMessageHash() {
        return messageHash;
    }
 
    public String getRecipient() {
        return recipient;
    }
 
    public String getMessageText() {
        return messageText;
    }
 
    // Full messaging flow: asks how many messages, then loops through each one //
    public static void sendMessagesFlow(Scanner sc) {
 
        System.out.print("\nHow many messages would you like to send?: ");
 
        int numMessages = 0;
 
        // Keep asking until user enters a valid whole number //
        boolean validNum = false;
        do {
            String input = sc.nextLine();
 
            // Check every character is a digit //
            boolean isNumber = true;
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c < '0' || c > '9') {
                    isNumber = false;
                }
            }
 
            if (isNumber && input.length() > 0) {
                numMessages = Integer.parseInt(input);
                validNum = true;
            } else {
                System.out.print("Please enter a valid number: ");
            }
 
        } while (!validNum);
 
        // Loop through each ChatMessage the user wants to send //
        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + numMessages + " ---");
 
            // Validate recipient number before accepting it //
            String recipient = "";
            boolean validRecipient = false;
            do {
                System.out.print("\nEnter recipient cell number (international format e.g. +27XXXXXXXXX, max 10 chars): ");
                recipient = sc.nextLine();
 
                // Must start with + and be 10 chars or less //
                if (recipient.length() <= 12 && recipient.startsWith("+")) {//10->12//
                    validRecipient = true;
                } else {
                    System.out.println("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                }
            } while (!validRecipient);
 
            // Validate message length before accepting it //
            String messageText = "";
            boolean validMessage = false;
            do {
                System.out.print("\nEnter your message (max 250 characters): ");
                messageText = sc.nextLine();
 
                if (messageText.length() > 250) {
                    // Show how many characters over the limit the message is //
                    int excess = messageText.length() - 250;
                    System.out.println("Please enter a message of less than 250 characters.");
                    System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                } else {
                    validMessage = true;
                    System.out.println("\nMessage sent.");
                }
            } while (!validMessage);
 
            // Create the ChatMessage object with validated inputs //
            ChatMessage msg = new ChatMessage(recipient, messageText);
 
            // Display the full ChatMessage details to the user //
            System.out.println("\n--- Message Details ---");
            System.out.println("Message ID: " + msg.getMessageID());
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
 
            // Ask user what to do with the ChatMessage //
            String sentStatus = msg.SentMessage(sc);
            System.out.println(sentStatus);
        }
 
        // After all messages, show the full list and total count //
        System.out.println(printMessages());
        System.out.println("\nTotal messages sent this session: " + returnTotalMessages());
    }
}