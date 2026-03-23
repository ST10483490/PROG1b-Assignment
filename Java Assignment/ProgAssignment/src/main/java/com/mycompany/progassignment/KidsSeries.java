/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progassignment;

/**
 *
 * @author Student
 */
public class KidsSeries extends SeriesModel {
    private String parentalGuidance;

    public KidsSeries(String id, String name, String age, String episodes, String parentalGuidance) {
        super(id, name, age, episodes); // call parent constructor
        this.parentalGuidance = parentalGuidance;
    }

    public String getParentalGuidance() { return parentalGuidance; }
    public void setParentalGuidance(String parentalGuidance) { this.parentalGuidance = parentalGuidance; }

    @Override
    public void printDetails() {
        super.printDetails(); // print parent details
        System.out.println("PARENTAL GUIDANCE: " + parentalGuidance);
        System.out.println("===================================");
    }
}

