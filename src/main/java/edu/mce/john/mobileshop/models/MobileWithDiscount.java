package edu.mce.john.mobileshop.models;

public class MobileWithDiscount {
    private Long id;
    private String brand;
    private String model;
    private Integer year_launched;
    private Double price;
    private Double discountedPrice;

    public MobileWithDiscount() {
    }

    public MobileWithDiscount(Long id, String brand, String model, Integer year_launched, Double price, Double discountedPrice) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year_launched = year_launched;
        this.price = price;
        this.discountedPrice = discountedPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear_launched() {
        return year_launched;
    }

    public void setYear_launched(Integer year_launched) {
        this.year_launched = year_launched;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(Double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    @Override
    public String toString() {
        return String.format("%-10d%-15s%-20s%-10d%-15.2f%-15.2f",
                this.id,this.brand,this.model,this.year_launched,this.price,this.discountedPrice);
    }
}
