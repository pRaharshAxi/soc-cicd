package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.*;


@RestController
@RequestMapping("/api/v1/laptops")
public class LaptopController {
    
    private final LaptopService service;

    @Autowired
    public LaptopController(LaptopService service){

        this.service=service;
    }

    //POST
    @PostMapping
    public ResponseEntity<Laptop> create(@RequestBody Laptop entity){

        return ResponseEntity.ok(service.saveLaptop(entity));

    }

    //GET
    @GetMapping
    public ResponseEntity<List<Laptop>> getAll(){
        return ResponseEntity.ok(service.getAlllaptops());
    }

    //Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Laptop> getById(@PathVariable Long id){
        return service.getLaptopById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());

    }

    // 4. PUT (Update)
    @PutMapping("/{id}")
    public ResponseEntity<Laptop> update(@PathVariable Long id, @RequestBody Laptop details) {
        try {
            return ResponseEntity.ok(service.updateLaptop(id, details));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. DELETE (Delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteLaptop(id);
        return ResponseEntity.ok("Deleted successfully with id: " + id);
    }

}
