package com.ibm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    // ✅ Getter
    public int getId() {
        return id;
    }

    // ✅ Setter
    public void setId(int id) {
        this.id = id;
    }

    // ✅ Getter
    public String getName() {
        return name;
    }

    // ✅ Setter
    public void setName(String name) {
        this.name = name;
    }
}