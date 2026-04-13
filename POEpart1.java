/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.poepart1;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class POEpart1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Creating an object
        Login_class scanner = new Login_class();
        System.out.println("=== Project Registration===");

// Input
        System.out.println("Enter username: ");
        String username = input.nextLine();
        scanner.setUsername(username);
        if (scanner.checkUserName()) {
            System.out.println("username successfully captured");
        } else {
            System.out.println("username not successfully captured");
        }
        System.out.println("Enter password: ");
        String password = input.nextLine();
        scanner.setPassword(password);

        if (scanner.checkPasswordComplexity()) {
            System.out.println("password successfully captured");
        } else {
            System.out.println("password not successfully captured");
        }

        System.out.println("Enter South African cellphone number: ");
        String cellPhonenumber = input.nextLine();
        scanner.setCellphoneNumber(cellPhonenumber);

        if (scanner.checkCellPhoneNumber()) {
            System.out.println("phoneNumber successfully captured");
        } else {
            System.out.println("phoneNumber not successfully");
        }

// Registration Validation
        String registrationMessage = scanner.registerUser();
        System.out.println(registrationMessage);

// Display Validation
        if (registrationMessage.equals("User has been registered successfully")) {
            System.out.println("=== Login ===");

            System.out.println("Enter username: ");
            String loginUsername = input.nextLine();

            System.out.println("Enter password: ");
            String loginPassword = input.nextLine();

            boolean loginStatus = scanner.loginUser(loginUsername, loginPassword);

            System.out.println(scanner.returnLoginStatus(loginStatus));
        }
    }
}
