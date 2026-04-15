/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package com.mycompany.registrationlogin;

/**
 *
 * @author lab_services_student
 */
/**
 * Main Class
 * ----------------------------------------
 * This class runs the Registration Login System.
 * It allows the user to enter their details,
 * register, and then attempt to log in.
 *
 * Author: Nsovo Khoza
 * Student Number: st10535520
 * Date: 2026-04-14
 */

import java.util.Scanner;
     
public class Main {

    public static void main (String [] args) { 
        
        //Create Scanner object to read user input from keyboard
        Scanner scanner = new Scanner(System.in);
        
       //Display registration section header
        System.out.println("=== User Registration ===");
  
        //Ask for user's first name
        System.out.println("what is your given name?");
        String givenName = scanner.nextLine();
  
        //Ask user's last name  
        System.out.println("what is your family name?");
        String familyName = scanner.nextLine();
  
       //Ask user to create user name
       System.out.println("Please create a username?: ");
       String loginId = scanner.nextLine();

      //Ask user to create password
      System.out.println("Please create a password: ");
      String loginPassword = scanner.nextLine();

      //Ask for South African phone number
      System.out.println("Enter SA phone number (+27...): ");
      String contactNumber = scanner.nextLine();

      //Create object of Registration class with user details
      Registrationlogin account = new Registrationlogin(
     givenName,
     familyName,
     loginId,
     loginPassword,
     contactNumber
     );

     //Attempt to register user and store feedback message
     String registrationFeedback = account.registerUser();
     System.out.println(registrationFeedback);

     //Only allow login if registration was sucessful
     if (registrationFeedback !=null && registrationFeedback.contains("sucessfully")){
    
     // Display login section header
     System.out.println("\n=== Login ===");

     //Ask user to enter username
     System.out.println(" Enter your username: ");
     String enteredLoginId = scanner.nextLine();

     //Ask user to enter password
     System.out.println("Enter your password: ");
     String enteredPassword = scanner.nextLine();

     //Check if login details are correct
     boolean isAuthenticated = account.loginUser(enteredLoginId, enteredPassword);

     //Get login message(success or failure)
     String loginMessage = account.returnLoginStatus(isAuthenticated);

     //Display login result message
     System.out.println(loginMessage);
     }

      //Close scanner to prevent resource leak
     scanner. close();
     }
     }

     
     
   
    
    
    

