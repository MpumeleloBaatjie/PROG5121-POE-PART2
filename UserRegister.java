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
import java.util.Scanner;
 
class UserRegister {
 
    //Store all app user's information as many people may register//
    static ArrayList<String> usernames = new ArrayList<>();
    static ArrayList<String> passwords = new ArrayList<>();
    static ArrayList<String> phoneNumbers = new ArrayList<>();
    static ArrayList<String> firstNames = new ArrayList<>();
    static ArrayList<String> surnames = new ArrayList<>();
 
    //This method returns if the username meets registration requirements//
    public static boolean checkUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }
 
    //Returning if password meets registration requirements//
    public static boolean checkPasswordComplexity(String password) {
        boolean lengthCheck = password.length() >= 8;
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        return lengthCheck && hasUpper && hasNumber && hasSpecial;
    }
 
    //checking if phone number meets registration requirements//
    public static boolean checkCellPhoneNumber(String phone) {
        return phone.matches("^\\+27\\d{9}$");
    }
 
    // Checks that name or surname is not empty and contains only letters //
    public static boolean checkName(String name) {
        if (name.length() == 0) {
            return false;
        }
        // Loops through each character to make sure it is a letter //
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }
 
    // Register method//
    public static String registerUser(Scanner sc) {
        //Declaring all variables needed for method//
        String username;
        String password;
        String phone;
        String firstName;
        String surname;
 
        // First name loop that keeps asking user until a valid name is entered //
        do {
            System.out.print("\nEnter your first name: ");
            firstName = sc.nextLine();
            if (!checkName(firstName)) {
                System.out.println("Invalid first name. Please enter letters only.");
            }
        } while (!checkName(firstName));
 
        // Surname loop that keeps asking user  until a valid surname is entered //
        do {
            System.out.print("\nEnter your surname: ");
            surname = sc.nextLine();
            if (!checkName(surname)) {
                System.out.println("Invalid surname. Please enter letters only.");
            }
        } while (!checkName(surname));
 
        // Username loop that keeps looping until username is valid AND not taken //
        do {
            //Username complexity conditions should be met or it will loop//
            System.out.print("\nEnter username (no more than 5 characters and must contain an underscore('_')): ");
            username = sc.nextLine();
            if (!checkUsername(username)) {
                System.out.println("\nInvalid username.");
            } else if (usernames.contains(username)) {
                System.out.println("Username already exists. Please choose a different one.");
                username = "";
            }
        // Loop continues if username fails check OR if it was reset because it already exists //
        } while (!checkUsername(username) || username.equals(""));
 
        //Capturing user password//
        do {
            
            System.out.print("\nEnter password (at least 8 characters, a capital letter, a number and a special character): ");
            password = sc.nextLine();
            if (!checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.");
            }
        } while (!checkPasswordComplexity(password));
 
        // Capturing user cellphone number//
        do {
            System.out.print("\nEnter phone (+27XXXXXXXXX): ");
            phone = sc.nextLine();
            if (!checkCellPhoneNumber(phone)) {
                System.out.println("Cellphone number incorrectly formatted or does not contain international code.");
            }
        } while (!checkCellPhoneNumber(phone));
 
        // Storing user onto the app memory//
        usernames.add(username);
        passwords.add(password);
        phoneNumbers.add(phone);
        firstNames.add(firstName);
        surnames.add(surname);
 
        return "\nRegistration successful!\n______________________________________";
    }
}
