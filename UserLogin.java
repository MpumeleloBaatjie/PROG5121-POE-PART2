/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author baatj
 */
import java.util.Scanner;


class UserLogin {
 
    //Checking successful login that takes username and password and returns true or false//
    public static boolean checkLoginDetails(String username, String password) {
        for (int i = 0; i < UserRegister.usernames.size(); i++) {
            if (UserRegister.usernames.get(i).equals(username) &&
                UserRegister.passwords.get(i).equals(password)) {
                return true;
            }
        }
        return false;
    }
 
    // Returns login successful or failed message //
    public static String returnLoginStatus(boolean status) {
        if (status) {
            return "\nLogin successful!\n_________________________________\n ------------WELCOME BACK TO CHIT CHAT---------- \n";
        } else {
            return "Invalid username or password.\n";
        }
    }
 
    // Finds and returns the full name of the user that just logged in //
    public static String returnLoggedInUserName(String username) {
        for (int i = 0; i < UserRegister.usernames.size(); i++) {
            if (UserRegister.usernames.get(i).equals(username)) {
                // Get the matching first name and surname from UserRegister lists //
                return UserRegister.firstNames.get(i) + " " + UserRegister.surnames.get(i);
            }
        }
        return "";
    }
 
    // Login loop method that keeps looping until correct credentials are entered //
    // Returns true so ChatApp knows login was successful and can open CHIT CHAT //
    public static boolean loginLoop(Scanner sc) {
 
        String username;
        String password;
        boolean success = false;
 
        do {
            System.out.print("Enter username: ");
            username = sc.nextLine();
 
            System.out.print("Enter password: ");
            password = sc.nextLine();
 
            // Using checkLoginDetails to verify credentials against UserRegister lists //
            success = checkLoginDetails(username, password);
 
            System.out.println(returnLoginStatus(success));
 
            if (!success) {
                System.out.println("\nTry again.\n");
            } else {
                // Login was successful so greet the user by their full name //
                String fullName = returnLoggedInUserName(username);
                System.out.println("\nWelcome back, " + fullName + "!\n");
            }
 
        } while (!success);
 
        // Return true so ChatApp knows login was successful and can open QuickChat //
        return true;
    }
}
