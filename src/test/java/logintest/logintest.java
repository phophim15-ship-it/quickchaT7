/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package logintest;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
 
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author phoph
 */
public class logintest {
    
    
    
/**
 * JUnit 5 Test Class for Login.java
 * Tests: checkUserName, checkPasswordComplexity, checkCellphoneNumber,registerUser, loginUser, returnLoginStatus
 * 
 */

    private java loginSystem;

    @BeforeEach
    void setUp() {
        loginSystem = new java();
    }

    // ─────────────────────────────────────────────
    // checkUserName Tests
    // ─────────────────────────────────────────────

    @Test
    void testCheckUserName_ValidUsername() {
        // Contains underscore and length <= 5
        assertTrue(loginSystem.checkUserName("jo_n"), 
            "Username with underscore and length <= 5 should be valid");
    }

    @Test
    void testCheckUserName_NoUnderscore() {
        assertFalse(loginSystem.checkUserName("john"), 
            "Username without underscore should be invalid");
    }

    @Test
    void testCheckUserName_TooLong() {
        // Has underscore but length > 5
        assertFalse(loginSystem.checkUserName("john_doe"), 
            "Username longer than 5 characters should be invalid");
    }

    @Test
    void testCheckUserName_ExactlyFiveChars() {
        assertTrue(loginSystem.checkUserName("j_doe"), 
            "Username with exactly 5 characters and underscore should be valid");
    }

    @Test
    void testCheckUserName_OnlyUnderscore() {
        assertTrue(loginSystem.checkUserName("_"), 
            "A single underscore is technically valid (length 1, contains '_')");
    }

    // ─────────────────────────────────────────────
    // checkPasswordComplexity Tests
    // ─────────────────────────────────────────────

    @Test
    void testCheckPasswordComplexity_ValidPassword() {
        assertTrue(loginSystem.checkPasswordComplexity("Password1!"), 
            "Password with capital, number, special char, and 8+ chars should be valid");
    }

    @Test
    void testCheckPasswordComplexity_NoCapital() {
        assertFalse(loginSystem.checkPasswordComplexity("password1!"), 
            "Password without a capital letter should be invalid");
    }

    @Test
    void testCheckPasswordComplexity_NoNumber() {
        assertFalse(loginSystem.checkPasswordComplexity("Password!A"), 
            "Password without a number should be invalid");
    }

    @Test
    void testCheckPasswordComplexity_NoSpecialChar() {
        assertFalse(loginSystem.checkPasswordComplexity("Password1"), 
            "Password without a special character should be invalid");
    }

    @Test
    void testCheckPasswordComplexity_TooShort() {
        assertFalse(loginSystem.checkPasswordComplexity("Pa1!"), 
            "Password shorter than 8 characters should be invalid");
    }

    @Test
    void testCheckPasswordComplexity_ExactlyEightChars() {
        assertTrue(loginSystem.checkPasswordComplexity("Pass1!aA"), 
            "Password with exactly 8 characters meeting all requirements should be valid");
    }

    // ─────────────────────────────────────────────
    // checkCellphoneNumber Tests
    // ─────────────────────────────────────────────

    @Test
    void testCheckCellphoneNumber_ValidNumber() {
        assertTrue(loginSystem.checkCellphoneNumber("+27831234567"), 
            "Valid SA number starting with +27 and 9 digits should pass");
    }

    @Test
    void testCheckCellphoneNumber_MissingCountryCode() {
        assertFalse(loginSystem.checkCellphoneNumber("0831234567"), 
            "Number without +27 prefix should be invalid");
    }

    @Test
    void testCheckCellphoneNumber_TooShort() {
        assertFalse(loginSystem.checkCellphoneNumber("+2783123456"), 
            "Number with fewer than 9 digits after +27 should be invalid");
    }

    @Test
    void testCheckCellphoneNumber_TooLong() {
        assertFalse(loginSystem.checkCellphoneNumber("+278312345678"), 
            "Number with more than 9 digits after +27 should be invalid");
    }

    @Test
    void testCheckCellphoneNumber_WithLetters() {
        assertFalse(loginSystem.checkCellphoneNumber("+27abc123456"), 
            "Number containing letters should be invalid");
    }

    // ─────────────────────────────────────────────
    // registerUser Tests
    // ─────────────────────────────────────────────

    @Test
    void testRegisterUser_Success() {
        String result = loginSystem.registerUser("jo_n", "Password1!", "+27831234567");
        assertEquals("User successfully registered.", result, 
            "Valid inputs should result in successful registration");
    }

    @Test
    void testRegisterUser_InvalidUsername() {
        String result = loginSystem.registerUser("johndoe", "Password1!", "+27831234567");
        assertTrue(result.contains("Username is not correctly formatted"), 
            "Invalid username should return appropriate error message");
    }

    @Test
    void testRegisterUser_InvalidPassword() {
        String result = loginSystem.registerUser("jo_n", "weakpass", "+27831234567");
        assertTrue(result.contains("Password is not correctly formatted"), 
            "Weak password should return appropriate error message");
    }

    @Test
    void testRegisterUser_InvalidPhone() {
        String result = loginSystem.registerUser("jo_n", "Password1!", "0831234567");
        assertTrue(result.contains("Cell phone number incorrectly formatted"), 
            "Invalid phone number should return appropriate error message");
    }

    @Test
    void testRegisterUser_AllInvalid_UsernameCheckedFirst() {
        // Username is checked first, so that error should be returned
        String result = loginSystem.registerUser("toolongname", "weak", "badphone");
        assertTrue(result.contains("Username is not correctly formatted"), 
            "Username validation should be checked before other validations");
    }

    // ─────────────────────────────────────────────
    // loginUser Tests
    // ─────────────────────────────────────────────

    @Test
    void testLoginUser_CorrectCredentials() {
        loginSystem.registerUser("jo_n", "Password1!", "+27831234567");
        assertTrue(loginSystem.loginUser("jo_n", "Password1!"), 
            "Login with correct credentials should return true");
    }

    @Test
    void testLoginUser_WrongPassword() {
        loginSystem.registerUser("jo_n", "Password1!", "+27831234567");
        assertFalse(loginSystem.loginUser("jo_n", "WrongPass1!"), 
            "Login with wrong password should return false");
    }

    @Test
    void testLoginUser_WrongUsername() {
        loginSystem.registerUser("jo_n", "Password1!", "+27831234567");
        assertFalse(loginSystem.loginUser("wrong", "Password1!"), 
            "Login with wrong username should return false");
    }

    @Test
    void testLoginUser_BothWrong() {
        loginSystem.registerUser("jo_n", "Password1!", "+27831234567");
        assertFalse(loginSystem.loginUser("baduser", "badpass"), 
            "Login with both wrong username and password should return false");
    }

    @Test
    void testLoginUser_WithoutRegistration() {
        // No registration done — storedUsername/Password are null
        assertFalse(loginSystem.loginUser("jo_n", "Password1!"), 
            "Login without prior registration should return false");
    }

    // ─────────────────────────────────────────────
    // returnLoginStatus Tests
    // ─────────────────────────────────────────────

    @Test
    void testReturnLoginStatus_SuccessfulLogin() {
        String result = loginSystem.returnLoginStatus(true, "John", "Doe");
        assertEquals("Welcome John, Doe it is great to see you again.", result, 
            "Successful login should return a welcome message with the user's full name");
    }

    @Test
    void testReturnLoginStatus_FailedLogin() {
        String result = loginSystem.returnLoginStatus(false, "John", "Doe");
        assertEquals("Username or password incorrect, please try again.", result, 
            "Failed login should return an error message");
    }

    @Test
    void testReturnLoginStatus_FailedLogin_IgnoresName() {
        // Names should be irrelevant when login fails
        String result = loginSystem.returnLoginStatus(false, "Alice", "Smith");
        assertEquals("Username or password incorrect, please try again.", result, 
            "Failed login message should not include the user's name");
    }

    // ─────────────────────────────────────────────
    // Integration-style Tests
    // ─────────────────────────────────────────────

    @Test
    void testFullFlow_RegisterThenLogin() {
        String regResult = loginSystem.registerUser("a_b", "Secure1@", "+27711234567");
        assertEquals("User successfully registered.", regResult);

        BooleanSupplier loginStatus = loginSystem.loginUser("a_b", "Secure1@");
        assertTrue(loginStatus);

        String welcomeMsg = loginSystem.returnLoginStatus(loginStatus, "Alice", "Brown");
        assertEquals("Welcome Alice, Brown it is great to see you again.", welcomeMsg);
    }

    @Test
    void testFullFlow_FailedRegistration_PreventLogin() {
        // Bad username — registration should fail
        String regResult = loginSystem.registerUser("toolong", "Secure1@", "+27711234567");
        assertFalse(regResult.contains("successfully"), 
            "Registration should fail for invalid username");

        // Login should also fail since nothing was stored
        assertFalse(loginSystem.loginUser("toolong", "Secure1@"), 
            "Login should fail if registration did not succeed");
    }
}


    

