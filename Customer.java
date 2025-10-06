package main.java.com.shop.model;
import java.io.Serializable;
import java.time.LocalDate;

public class Customer{

    private String CustomerID;
    private String Name;
    private String Phone;
    private String Email;
    private String Address;
    private String Birthday;
    private String CustomerType;
    private double Point;
    private String Status;

    public Customer(){
    }
    public Customer(String CustomerID, String Name, String Phone, String Email, String Address, String Birthday, String CustomerType, double Point, String Status){
        this.CustomerID = CustomerID;
        this.Name = Name;
        this.Phone = Phone;
        this.Email = Email;
        this.Address = Address;
        this.Birthday = Birthday;
        this.CustomerType = CustomerType;
        this.Point = Point;
        this.Status = Status;
    }
    public String getCustomerID(){
        return CustomerID;
    }
    public void setCustomerID(String CustomerID){
        this.CustomerID = CustomerID;
    }
    public String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name = Name;
    }
    public String getPhone(){
        return Phone;
    }
    public void setPhone(String Phone){
        this.Phone = Phone;
    }
    public String getEmail(){
        return Email;
    }
    public void setEmail(String Email){
        this.Email = Email;
    }
    public String getAddress(){
        return Address;
    }
    public void setAddress(String Address){
        this.Address = Address;
    }
    public String getBirthday(){
        return Birthday;
    }
    public void setBirthday(String Birthday){
        this.Birthday = Birthday;
    }
    public String getCustomerType(){
        return CustomerType;
    }
    public void setCustomerType(String CustomerType){
        this.CustomerType = CustomerType;
    }
    public double getPoint(){
        return Point;
    }
    public void setPoint(Double Point){
        this.Point = Point;
    }
    public String getStatus(){
        return Status;
    }
    public void setStatus(String Status){
        this.Status = Status;
    }
    @Override
    public String toString(){
        return CustomerID + "," + Name + "," + Phone + "," + Email + "," + Address + "," + Birthday + "," + CustomerType + "," + Point + "," + Status ;
    }
    public static Customer fromString(String line){
        String[] parts = line.split(",");
        if (parts.length != 9) return null;
        try{
            return new Customer(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5],
                    parts[6],
                    Double.parseDouble(parts[7]),
                    parts[8]);
        }catch (Exception e){
            return null;
        }
    }
}