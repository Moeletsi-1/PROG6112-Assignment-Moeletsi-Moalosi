package com.mycompany.hospitalsystems;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 *
 * @author moele
 */
public class HospitalUnitTest {
    
    private List<data> testDataList;
    private Map<String, String> testBedOccupancy;
    private String[][] testWardBeds;
    
    @BeforeEach
    public void setUp() {
        testDataList = new ArrayList<>();
        testBedOccupancy = new HashMap<>();
        testWardBeds = new String[4][5];
         int count = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                testWardBeds[i][j] = String.format("B%02d", count++);
            }
        }
        }
    private boolean registerPatientLogic(data patient) {
        for (data p : testDataList) {
            if (p.getPatientId().equalsIgnoreCase(patient.getPatientId())) {
                return false; 
            }
        }
        testDataList.add(patient);
        return true;
    }

    private data searchPatientLogic(String id) {
        for (data p : testDataList) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
              }
        return null;
    }
    private boolean allocateBedLogic(String patientId, String bedId) {
        data patient = searchPatientLogic(patientId);
        if (patient == null || patient.getPatientCategory() != PatientCategory.INPATIENT) {
            return false;
        }
        if (testBedOccupancy.containsValue(patientId)) {
            return false; 
        }
        if (testBedOccupancy.containsKey(bedId)) {
            return false; 
        }
        
        boolean validBed = false;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (testWardBeds[i][j].equals(bedId)) validBed = true;
            }
        }
        if (!validBed) return false;

        testBedOccupancy.put(bedId, patientId);
        return true;
    }

    @Test
    public void testRegisterPatient() {
        data p = new data("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        boolean success = registerPatientLogic(p);
        
        assertTrue(success);
        assertEquals(1, testDataList.size());
    }

    
    @Test
    public void testPreventDuplicatePatientIds() {
        data p1 = new data("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        data p2 = new data("P01", "Jane", "Smith", 25, "Female", "Cold", PatientCategory.OUTPATIENT);
        
        registerPatientLogic(p1);
        boolean success = registerPatientLogic(p2); 
        
        assertFalse(success);
        assertEquals(1, testDataList.size());
    }

    
    @Test
    public void testSearchPatient() {
        data p = new data("P02", "Alex", "Jones", 45, "Male", "Injury", PatientCategory.EMERGENCY);
        registerPatientLogic(p);
        
        data found = searchPatientLogic("P02");
        assertNotNull(found);
        assertEquals("Alex", found.getFirstName());
    }

    @Test
    public void testUpdatePatientDetails() {
        data p = new data("P03", "Mary", "Smith", 22, "Female", "Observation", PatientCategory.OUTPATIENT);
        registerPatientLogic(p);
        
        data found = searchPatientLogic("P03");
        assertNotNull(found);
        found.setFirstName("Marie"); 
        found.setAge(23);
        
        assertEquals("Marie", testDataList.get(0).getFirstName());
        assertEquals(23, testDataList.get(0).getAge());
    }

  
    @Test
    public void testDeletePatient() {
        data p = new data("P04", "Bob", "Brown", 50, "Male", "Checkup", PatientCategory.OUTPATIENT);
        registerPatientLogic(p);
        
        data found = searchPatientLogic("P04");
        testDataList.remove(found);
        
        assertEquals(0, testDataList.size());
        assertNull(searchPatientLogic("P04"));
    }

    @Test
    public void testAllocateBed() {
        data p = new data("P05", "Sam", "Green", 40, "Male", "Surgery", PatientCategory.INPATIENT);
        registerPatientLogic(p);
        
        boolean success = allocateBedLogic("P05", "B01");
        assertTrue(success);
        assertEquals("P05", testBedOccupancy.get("B01"));
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {
        data p1 = new data("P06", "PatientOne", "Test", 35, "Male", "Fever", PatientCategory.INPATIENT);
        data p2 = new data("P07", "PatientTwo", "Test", 29, "Female", "Cough", PatientCategory.INPATIENT);
        registerPatientLogic(p1);
        registerPatientLogic(p2);
        
        allocateBedLogic("P06", "B02");
        boolean success = allocateBedLogic("P07", "B02"); 
        
        assertFalse(success);
    }

    @Test
    public void testPreventBedAllocationWhenWardFull() {
        for (int i = 1; i <= 20; i++) {
            testBedOccupancy.put(String.format("B%02d", i), "DummyID" + i);
        }
        
        data freshInpatient = new data("P99", "New", "Inpatient", 60, "Female", "Recovery", PatientCategory.INPATIENT);
        registerPatientLogic(freshInpatient);
        
        boolean success = allocateBedLogic("P99", "B01"); 
        assertFalse(success);
    }

    @Test
    public void testReleaseBed() {
        data p = new data("P08", "Tim", "Cook", 55, "Male", "DischargeReady", PatientCategory.INPATIENT);
        registerPatientLogic(p);
        allocateBedLogic("P08", "B05");
        
        String clearedPatientId = testBedOccupancy.remove("B05");
        
        assertEquals("P08", clearedPatientId);
        assertFalse(testBedOccupancy.containsKey("B05"));
    }

    @Test
    public void testSortPatientsBySurname() {
        data p1 = new data("P03", "Charlie", "Zeta", 19, "Male", "None", PatientCategory.OUTPATIENT);
        data p2 = new data("P01", "Alpha", "Alpha", 45, "Female", "None", PatientCategory.OUTPATIENT);
        data p3 = new data("P02", "Bravo", "Mano", 32, "Male", "None", PatientCategory.OUTPATIENT);
        
        registerPatientLogic(p1);
        registerPatientLogic(p2);
        registerPatientLogic(p3);
        
        
        testDataList.sort(Comparator.comparing(data::getLastName));
        
        assertEquals("Alpha", testDataList.get(0).getLastName()); 
        assertEquals("Mano", testDataList.get(1).getLastName());
        assertEquals("Zeta", testDataList.get(2).getLastName());  
    }

    private void assertTrue(boolean success) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(int i, int size) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(String alpha, String lastName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertFalse(boolean containsKey) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNull(data searchPatientLogic) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertNotNull(data found) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
    
    
    
    
 }
