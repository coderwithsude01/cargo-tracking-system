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


public class Consigne {
     private String  TC;
    private String name;
    private String surName;
    private String Gsm;
    private String id;
    private String Adres;
    private String email;
    
    
    private static ArrayList<Consigne> allConsignes = new ArrayList<>();
    
   

    public Consigne(String TC ,String name, String surName, String Gsm,  String email, String Adres) {
        this.TC = TC;
        this.name = name;
        this.surName = surName;
        this.Gsm = Gsm;
         this.email = email;
        this.Adres = Adres;
        
    }

    public String getName() {
        return name;
    }

    public String getSurName() {
        return surName;
    }

   

    public String getAdres() {
        return Adres;
    }

    public String getEmail() {
        return email;
    }

    public String getTC() {
        return TC;
    }

    public String getGsm() {
        return Gsm;
    }
   
     public static void addConsigne(Consigne consigne) {
    allConsignes.add(consigne);
}
    public static ArrayList<Consigne> getAllConsignes() {
        return allConsignes;
    }
    
    
}
