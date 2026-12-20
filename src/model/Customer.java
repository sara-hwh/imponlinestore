package model;

public class Customer extends User{
    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void showRole(){
        System.out.println("Role: Customer");
    }
}
