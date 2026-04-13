/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poepart1;

/**
 *
 * @author Student
 */
public class Login_class {
 

    private String username;
    private String password;
    private String cellphoneNumber;

    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCellphoneNumber(String cellphoneNumber) {
        this.cellphoneNumber = cellphoneNumber;
    }

    // Registration validation
    public String registerUser() {

        if (!checkUserName()) {
            return "Username is not correctly formatted. It must contain an underscore and be no more than 5 characters.";
        }

        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted. It must be at least 8 characters, contain a capital letter, number, and special character.";
        }

        if (!checkCellPhoneNumber()) {
            return "Cellphone number is incorrectly formatted or does not contain international code.";
        }

        return "User has been registered successfully";
    }

    // Username validation
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // Password validation
    public boolean checkPasswordComplexity() {
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");
        boolean length = password.length() >= 8;

        return hasUpper && hasNumber && hasSpecial && length;
    }

    // South African phone validation (+27)
    public boolean checkCellPhoneNumber() {
        return cellphoneNumber.matches("^\\+27\\d{9}$");
    }

    // Login method
    public boolean loginUser(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Login status message
    public String returnLoginStatus(boolean loginStatus) {
        if (loginStatus) {
            return "Login successful";
        } else {
            return "Login failed: Username or password incorrect";
        }
    }
}
    

