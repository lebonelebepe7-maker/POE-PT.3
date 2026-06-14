/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchatapp;

/**
 *
 * @author Student
 */
class Login {
    
private String userName;
    private String password;
    private String cellPhoneNumber;
    
    public boolean checkUserName(String userName) {
        return userName != null && userName.contains("_") && userName.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>_+-].*");
        return hasUpper && hasDigit && hasSpecial;
    }  
    
    public boolean checkcellPhoneNumber(String cellPhoneNumber) {
        if (cellPhoneNumber == null) return false;
        return cellPhoneNumber.matches("^\\+[0-9]{11,12}$");
    }
      
    public String registerUser(String userName, String password, String cellPhoneNumber) {
        if (!checkUserName(userName)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkcellPhoneNumber(cellPhoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain an international code.";
        }
        
        this.userName = userName;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        return "User successfully registered";
    }
    
    public boolean loginUser(String userName, String password) {
        if (this.userName == null || this.password == null) {
            return false;
        }
        return this.userName.equals(userName) && this.password.equals(password);
    }
    
    public String returnLoginStatus(boolean success, String firstName, String lastName) {
        if (success) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}

