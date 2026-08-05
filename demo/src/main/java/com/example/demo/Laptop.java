package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="laptops")
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String model;

    @Column(name = "serialNumber")
    private String serialNumber;
    
    @Column(name = "labNumber")
    private int labNumber;

    //No argumenet constructor
    /*When Postman sends a JSON payload, frameworks like Jackson and Hibernate need to instantiate a new Laptop object before 
    they can map the incoming data or database rows to it. 
    They do this by calling a constructor that takes no parameters (public Laptop() {}).

    Because you explicitly defined a parameterized constructor, Java removes the default one it usually creates for you automatically.
    Without a no-arg constructor, Spring won't be able to turn your JSON into a Java object.*/

    public Laptop() {}

    public Laptop(Long id, String model, String serialNumber, int labNumber) {
        this.id = id;
        this.model = model;
        this.serialNumber = serialNumber;
        this.labNumber = labNumber;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    public void setLabNumber(int labNumber) {
        this.labNumber = labNumber;
    }
    public Long getId() {
        return id;
    }
    public String getModel() {
        return model;
    }
    public String getSerialNumber() {
        return serialNumber;
    }
    public int getLabNumber() {
        return labNumber;
    }

    

    






}
