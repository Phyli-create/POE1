/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


 
package com.mycompany.registrationlogin;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegistrationloginTest {

    @Test
    public void usernameShouldBeValid() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976" );
        

        boolean result = user.checkUserName();
        assertTrue(result);
    }

    @Test
    public void usernameShouldBeInvalid () {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyle!!!!!!",
                "Ch&&sec@ke99!",
                "+27838968976" );
        

        assertFalse(user.checkUserName());
    }

    @Test
    public void passwordIsValid() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976" );
        

        assertTrue (user.checkPasswordComplexity());
    }

    @Test
    public void passwordIsInvalid() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "password",
                "+27838968976");
        

        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    public void phoneNumberValid() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976");
        

        boolean valid = user.checkCellPhoneNumber("+27838968976");
        assertTrue(valid);
    }

    @Test
    public void phoneNumberInvalid() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "08966553" );
        

        assertFalse(user. checkCellPhoneNumber("08966553"));
    }

    @Test
    public void registerUserSuccessMessage() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976" );
        

        String message = user.registerUser();
        assertEquals("User has been registered successfully.", message);
    }

    @Test
    public void loginShouldPass() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976" );
        

        assertTrue(user.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void loginShouldFail() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976");
        

        assertFalse(user.loginUser("wrong", "wrong"));
    }

    @Test
    public void loginStatusSuccessMessage() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976"
        );

        String result = user.returnLoginStatus(true);

        assertEquals(
                "Welcome Kyle Smith, it is great to see you again.",
                result);
        
    }

    @Test
    public void loginStatusFailMessage() {
        Registrationlogin user = new Registrationlogin(
                "Kyle",
                "Smith",
                "kyl_1",
                "Ch&&sec@ke99!",
                "+27838968976"
        );

        assertEquals(
                "Username or password incorrect, please try again.",
                user.returnLoginStatus(false));
       
    }
}

