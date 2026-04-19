package org.example.ontap1_1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GadgetDTO {
    @NotBlank(message = "Ten khong duoc de trong")
    @Size(min = 3, message = "Ten phai tu 3 ki tu tro len")
    private String productName;
    @NotBlank(message = "brand khong duoc de trong")
    private String brand;
    @Min(value = 1, message = "So luong phai > 0")
    private Integer stockQuantity;
    private String productImage;

    public GadgetDTO() {
    }

    public GadgetDTO( String productName, String brand, Integer stockQuantity, String productImage) {
        this.productName = productName;
        this.brand = brand;
        this.stockQuantity = stockQuantity;
        this.productImage = productImage;
    }


    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }
}


