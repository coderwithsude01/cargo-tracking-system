package cargoApp;


import java.util.ArrayList;
import java.util.Date;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sudedemirhindi
 */
public class Shipper {
    
    private String name;
    private String surname;
    private String Gsm;
    private String  TC;
    private String Adres;
    private String email;
    
    private static ArrayList<Shipper> allShippers = new ArrayList<>();

    public Shipper(String TC,String name, String surname, String Gsm, String email,  String Adres) {
        this.name = name;
        this.surname = surname;
        this.Gsm = Gsm;
        this.TC = TC;
        this.Adres = Adres;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getsurname() {
        return surname;
    }

    public String getTC() {
        return TC;
    }

    public String getAdres() {
        return Adres;
    }

    public String getEmail() {
        return email;
    }

    public String getGsm() {
        return Gsm;
    }

     public static void addShipper(Shipper shipper) {
    allShippers.add(shipper);
}
    public static ArrayList<Shipper> getAllShippers() {
        return allShippers;
    }
    
  
    
    
    
    
}
