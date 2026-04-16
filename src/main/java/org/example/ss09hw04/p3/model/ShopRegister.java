package org.example.ss09hw04.p3.model;

public class ShopRegister {
    private String fullName;
    private String email;
    private String shopName;
    private String shopAddress;

    public ShopRegister() {
    }

    public ShopRegister(String fullName, String email, String shopName, String shopAddress) {
        this.fullName = fullName;
        this.email = email;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }
}
