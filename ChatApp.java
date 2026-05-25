/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;

/**
 *
 * @author baatj
 */
import java.util.Scanner;
//Calling all classes and methods in the main method//
public class ChatApp {
 
    public static void main(String[] args) {
        //CHAT APP HOME PAGE//
        System.out.println("**************************************************************************");
        System.out.println("=======||😎😎WELCOME TO CHIT CHAT😎😎||=======   \n====||📱SOUTH AFRICA'S FAVOURATE MESSENGER📱||====");
        System.out.println("**************************************************************************");
        Scanner sc = new Scanner(System.in);
        String choice;
 
        //Giving user option//
        do {
            System.out.println("--- MENU ---");
            System.out.println("->1. Register a CHIT CHAT account");
            System.out.println("->2. Login to my CHIT CHAT account");
            System.out.println("->3. Exit CHIT CHAT");
            System.out.print("_____________________________\nChoose an option(1-3): ");
            choice = sc.nextLine();
            System.out.println("___________________________\n");
 
            if (choice.equals("1")) {
                // Calling UserRegister class//
                String result = UserRegister.registerUser(sc);
                System.out.println(result);
            }
 
            else if (choice.equals("2")) {
                // Calling UserLogin loop ,returns true when login is successful //
                boolean loginSuccess = UserLogin.loginLoop(sc);
 
                // Only open CHIT CHAT if login was successful //
                if (loginSuccess) {
                    quickChatMenu(sc);
                }
            }
 
            else if (choice.equals("3")) {
                System.out.println("====GOODBYE====\nTHANK YOU FOR USING CHIT CHAT!\nCOME BACK SOON!");
            }
 
            else {
                System.out.println("INVALID OPTION");
            }
 
        } while (!choice.equals("3"));
    }
 
    // Chat app menu is shown after the user logs in successfully //
    public static void quickChatMenu(Scanner sc) {
 
        // Show the chat app welcome message //
        System.out.println("\n**************************************************************************");
        System.out.println("||||||||Welcome to CHIT CHAT||||||||");
        System.out.println("**************************************************************************");
 
        String menuChoice;
 
        // Keep showing the QuickChat menu until user selects Quit //
        do {
            System.out.println("\n--- CHIT CHAT MENU ---");
            System.out.println("->1. Send Messages");
            System.out.println("->2. Show recently sent messages");
            System.out.println("->3. Quit");
            System.out.print("\n____________________________\nChoose an option (1-3): ");
            menuChoice = sc.nextLine();
            System.out.println("\n__________________________\n");
 
            if (menuChoice.equals("1")) {
                // Start the full send messages flow from the ChatMessage class //
                ChatMessage.sendMessagesFlow(sc);
 
            } else if (menuChoice.equals("2")) {
                // Shows the user that this feature is still in development //
                System.out.println("Coming Soon.");
 
            } else if (menuChoice.equals("3")) {
                System.out.println("====GOODBYE====\nTHANK YOU FOR USING CHIT CHAT!");
 
            } else {
                System.out.println("INVALID OPTION");
            }
 
        } while (!menuChoice.equals("3"));
    }
}
