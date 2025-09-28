package com.geeks.lesson_8;

public class Burgers {

    private String name;
    private String imageUrl;
    private String price;


    public Burgers(String name, String imageUrl, String price) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.price = price;
    }

    public String getName() {
        return name;
    }


    public String getImageUrl() {
        return imageUrl;
    }

    public String getPrice() {
        return price;
    }
}