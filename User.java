package cargoApp;


import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sudedemirhindi
 */
public class User {
    
     private String userName;
     private String surName;
    private String password;
    private String email ; 
    
    private static ArrayList<User> allUsers= new ArrayList<>();
            

    public User(String userName,String surName ,  String email ,String password) {
        this.userName = userName;
        this.surName=surName;
         this.email= email;
        this.password = password;
       
        
        
       // allUsers.add(this);
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    //public boolean checkPassword( String inputPassword){
    //    return this.password.equals(inputPassword);
    //}

    //public static ArrayList<User> getAllUsers() {
     //   return allUsers;
   // }

    public String getSurName() {
        return surName;
    }

    public String getEmail() {
        return email;
    }
    public static void addUser(User user) {
    allUsers.add(user);
}
    public static ArrayList<User> getAllUsers() {
        return allUsers;
    }
    
    
}
