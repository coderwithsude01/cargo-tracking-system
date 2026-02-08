package cargoApp;


import cargoApp.Consigne;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sudedemirhindi
 */
public  class Cargo {

    static ArrayList<Cargo> getAllCargos() {
        return allCargos;
    }
    
    
    public String currentLocation;
    public String status;
    
    protected String billNo;
    private int quantity;
    private String product;
    private int price;
    
   private static ArrayList<Cargo> allCargos = new ArrayList<>();
    private Shipper shipper ;
    private Consigne consigne ;
    
  /*  private int Adres;
    private String typeOfPay;
    private int Date;
    private int senderİd;
    private int deliveryFee;
    private String shippingStatus;
  */  

    public Cargo(String billNo, String product,int quantity, int price , Shipper shipper, Consigne consigne ) {
       this.billNo = billNo;
        this.quantity = quantity;
        this.shipper = shipper;
        this.consigne = consigne;
        this.product = product;
        this.price = price;
        
        
       // cargoList.add(this);
        
    }

    public String getBillNo() {
        return billNo;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    


    public Shipper getShipper() {
        return shipper;
    }

    public void setShipper(Shipper shipper) {
        this.shipper = shipper;
    }

    public Consigne getConsigne() {
        return consigne;
    }

    public void setConsigne(Consigne consigne) {
        this.consigne = consigne;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

     public static void addCargos(Cargo cargo) {
    allCargos.add(cargo);
}
   
    
    
   
  
    
        
}
