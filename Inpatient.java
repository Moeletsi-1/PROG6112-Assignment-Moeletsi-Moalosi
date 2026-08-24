/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalsystems;

/**
 *
 * @author moele
 */
public class Inpatient extends data{
    private String wardNumber;
    private String bedNumber;

    public Inpatient(String patientId, String firstName, String lastName, int age, 
                     String gender, String medicalCondition, PatientCategory patientCategory, 
                     String wardNumber, String bedNumber) {
        super(patientId, firstName, lastName, age, gender, medicalCondition, patientCategory);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    public String getWardNumber() { return wardNumber; }
    public void setWardNumber(String wardNumber) { this.wardNumber = wardNumber; }

    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    @Override
    public void displayDetails() {
        System.out.printf("ID: %s | Name: %s %s | Age: %d | Gender: %s | Condition: %s | Category: %s | Ward: %s | Bed: %s\n",
                getPatientId(), getFirstName(), getLastName(), getAge(), getGender(), 
                getMedicalCondition(), getPatientCategory(), wardNumber, bedNumber);
    }
    
}
