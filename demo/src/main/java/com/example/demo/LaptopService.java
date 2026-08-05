package com.example.demo;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@SuppressWarnings("null")
public class LaptopService {
    
    private final LaptopRepository repository;

    @Autowired
    public LaptopService(LaptopRepository repository){

        this.repository=repository;
    }

    //CREATE
    public Laptop saveLaptop(Laptop laptop){
        return repository.save(laptop);
    }

    //READ ALL
    public List<Laptop> getAlllaptops(){
        return repository.findAll();
    }

    //READ ONE 
    public Optional<Laptop> getLaptopById(Long id){
        return repository.findById(id);
    }

    //UPDATE
    public Laptop updateLaptop(Long id, com.example.demo.Laptop details){

        Laptop existing =repository.findById(id).orElseThrow(()->new RuntimeException("Record not found with id:"+id));

        //Map the new fields to the existing database record
        //existing.setId(details.getId());
        existing.setModel(details.getModel());
        existing.setSerialNumber(details.getSerialNumber());
        existing.setLabNumber(details.getLabNumber());

        return repository.save(existing);
    }

    //DELETE
    public void deleteLaptop(Long id){
        repository.deleteById(id);
    }


}
