/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.poepart1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class Login_classTest {
    
    public Login_classTest() {
    }
    
   

    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Login_class instance = new Login_class();
        String expResult = "";
        String result = instance.registerUser();
        assertEquals(expResult, result);
      
    }

    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "kyl_1";
        Login_class instance = new Login_class();
        instance.setUsername(username);
        boolean expResult = true;
        boolean result = instance.checkUserName();
        assertEquals(expResult, result);
        
    }

        @Test
    public void testCheckUserNameIncorrect() {
        System.out.println("checkUserName");
        String username = "kyl!!!!!!!!!!!!!!!!!!!!";
        Login_class instance = new Login_class();
        instance.setUsername(username);
        boolean expResult = false;
        boolean result = instance.checkUserName();
        assertEquals(expResult, result);
        
    }
   
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        Login_class instance = new Login_class();
        String password = "Ch&&sec@ke99!";
        instance.setPassword(password);
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity();
        assertEquals(expResult, result);
       
    }
     @Test
    public void testCheckPasswordComplexityIncorrect() {
        System.out.println("checkPasswordComplexity");
        Login_class instance = new Login_class();
        String password = "password";
        instance.setPassword(password);
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity();
        assertEquals(expResult, result);
       
    }

    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        Login_class instance = new Login_class();
        String cellNum = "+27838968976";
        instance.setCellphoneNumber(cellNum);
        boolean expResult = true;
        boolean result = instance.checkCellPhoneNumber();
        assertEquals(expResult, result);
        
    }

       @Test
    public void testCheckCellPhoneNumberIncorrect() {
        System.out.println("checkCellPhoneNumber");
        Login_class instance = new Login_class();
        String cellNum = "08966553";
        instance.setCellphoneNumber(cellNum);
        boolean expResult = false;
        boolean result = instance.checkCellPhoneNumber();
        assertEquals(expResult, result);
        
    }
    
    
    /**
     * Test of loginUser method, of class Login_class.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        Login_class instance = new Login_class();
        instance.setUsername("kyl_1");
        instance.setPassword("Ch&&sec@ke99!");
        boolean expResult = true;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
        
    }

  
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean loginStatus = true;
        Login_class instance = new Login_class();
        String expResult = "Login successful";
        String result = instance.returnLoginStatus(loginStatus);
        assertEquals(expResult, result);
        
    }
    
}
