/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.citiesmodule;

public class Cities {

    private int id;
    private String name;
    private String code;
    private String abbrev;
    private String country;
    private double latitude;
    private double longitude;
    private String status;
    private String createdAt;
    private String updatedAt;

    public Cities() {
    }

    public Cities(int id, String name, String code, String abbrev,
            String country, double latitude, double longitude,
            String status, String createdAt, String updatedAt) {

        this.id = id;
        this.name = name;
        this.code = code;
        this.abbrev = abbrev;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getAbbrev() {
        return abbrev;
    }

    public void setAbbrev(String abbrev) {
        this.abbrev = abbrev;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "\nID: " + id
                + "\nNombre: " + name
                + "\nCódigo: " + code
                + "\nAbreviatura: " + abbrev
                + "\nPaís: " + country
                + "\nLatitud: " + latitude
                + "\nLongitud: " + longitude
                + "\nEstado: " + status
                + "\nCreado: " + createdAt
                + "\nActualizado: " + updatedAt;
    }
}