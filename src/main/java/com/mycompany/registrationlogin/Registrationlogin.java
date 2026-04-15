/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.registrationlogin;

/**
 *
 * @author lab_services_student
 */
/**
 * Registration Login System
 * ----------------------------------------
 * This class handles user registration and login validation.
 * It validates username, password complexity, and phone number format.
 * It also allows a user to log in and returns appropriate messages.
 * 
 * Author: Nsovo Khoza
 * Student:st10535520
 * Date: 2026-04-14
 */
        
    public class Registrationlogin {
    
        //User's first name
     private final String givenName;
  //User's last name
    private final String familyName;
    // Username chosen by the user
    private final String loginId;
   //Password chosen by the user
    private final String loginPassword;
   //User's contact number
    private final String contactNumber;
    /**
     * Constructor to initialize user details during registration.
     * 
     * @param givenName User's first name
     * @param familyName User's last name
     * @param loginId Username
     * @param loginPassword Password
     * @param contactNumber Phone number
     */
    public Registrationlogin(String givenName, String familyName, String loginId , String loginPassword, String contactNumber){
        this.givenName=givenName;
        this.familyName=familyName;
        this.loginPassword=loginPassword;
        this.contactNumber=contactNumber;
        this.loginId=loginId;
    }
        /**
 * Checks whether the username is valid.
 * A valid username must:
 * - Not be null
 * - Contain an underscore (_)
 * - Be no more than 5 characters long
 * 
 * @return true if valid, false otherwise
 */           
                   
          public boolean checkUserName(){
          return loginId!=null&&loginId.contains("_")&&loginId.length()<=5;
    } /**
     * Validates password complexity.
     * Conditions:
     * - At least 8 characters long
     * - Must contain at least one uppercase letter
     * - Must contain at least one digit
     * - Must contain at least one special character
     * 
     * @return true if password meets all conditions, otherwise false
     */
        public boolean checkPasswordComplexity(){
         //Check if password is null or too short
          if (loginPassword==null|| loginPassword.length()<8){
              return false;
         } //Flags to track required character types
        boolean foundUpperCase = false;
        boolean foundDigit = false;
        boolean foundSpecial = false;
        //Loop through each character in the password
           for( int i = 0; i < loginPassword.length(); i++) {
            char ch = loginPassword.charAt(i);
           
            //Check for uppercase 
            if (Character.isUpperCase(ch)){ 
                foundUpperCase = true;
            //Check for numeric digit
            } else if (Character.isDigit(ch)){ 
                foundDigit = true;
            //Check for special character
            } else if (!Character.isLetterOrDigit(ch)){ 
                foundSpecial = true;
            }
        }
                  //Password is vaild only if all conditions are met         
        return foundUpperCase && foundDigit && foundSpecial;
    }   /**
     * Validates South African phone number format.
     * Format must start with +27 followed by 9 digits.
     * Example: +27838968976
     * 
     * @param contactNumber User's phone number
     * @return true if valid, otherwise false
     */
    public boolean checkCellPhoneNumber(String contactNumber) {
        return contactNumber !=null && contactNumber.matches("^\\+27\\d{9}$");
    } /**
     * Registers the user by validating all inputs.
     * Returns a message indicating success or specific error.
     * 
     * @return registration result message
     */
    public String registerUser() {
       //validate username
        if (!checkUserName()) {
            return   "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length." ; }
       //validate password
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }  // validate phone number
        if (!checkCellPhoneNumber(contactNumber)) {
            return "Cell phone number is incorrectly formatted or does not contain international code; please correct the number and try again.";          
        }   //if all validations pass
        return "User has been registered successfully.";
    }   
    /**
     * Verifies login credentials.
     * 
     * @param enteredUserName
     * @param enteredPassword Password entered by user
     * @return true if credentials match, otherwise false
     */
    public boolean loginUser(String enteredUserName, String enteredPassword){
        return enteredUserName !=null && enteredPassword !=null&& enteredUserName.equals(loginId)&& enteredPassword.equals(loginPassword);
                
    } //This method returns login status message
    public String returnLoginStatus (boolean status) {
        // Successful login message
        if (status) {
            return  "Welcome " + givenName+ " "+ familyName + ", it is great to see you again.";
        } else {
              //Failed login message
            return "Username or password incorrect, please try again.";
        }
    }
    }
     

/*
References:
ChatGPT – Used for guidance and explanation
*/

    

