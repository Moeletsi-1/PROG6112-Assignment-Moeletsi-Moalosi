package com.mycompany.hospitalsystems;

/**
 *
 * @author moele
 */
import com.mycompany.hospitalsystems.PatientCategory;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Hospitalsystems {
    
private static final String[][] wardBeds = new String[4][5]; 
private static final java.util.Map<String, String> bedOccupancy = new java.util.HashMap<>();

static {
    int bedNumber = 1;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            wardBeds[i][j] = String.format("B%02d", bedNumber++);
        }
    }
}

    private static final List<data> dataList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== HOSPITAL ADMISSION SYSTEM ===");
            System.out.println("1.Register New Patient");
            System.out.println("2.Search Patient by ID");
            System.out.println("3.Update Patient Details");
            System.out.println("4.Delete a Patient");
            System.out.println("5.Display All Registered Patients");
            System.out.println("6.Allocate Bed");
            System.out.println("7.Release Bed");
            System.out.println("8.View Ward Layout");
            System.out.println("9.View Available Beds");
            System.out.println("10.View Occupied Beds"); 
            System.out.println("11. Generate Reports");
            System.out.println("12.Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> displayAllPatients();
                case 6 -> allocateBed();
                case 7 -> releaseBed();
                case 8 -> displayWardLayout();
                case 9 -> availableBeds();
                case 10 -> bedsOccupied();
                case 11 -> generateReports();
                case 12 -> {
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void registerPatient() {
        System.out.println("\n--- Register New Patient ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();

        if (findPatientById(id) != null) {
            System.out.println("A patient with this ID already exists.");
            return;
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); 
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();
        
        System.out.print("Enter Category (INPATIENT, OUTPATIENT, EMERGENCY): ");
        String categoryInput = scanner.nextLine().toUpperCase();
        PatientCategory category = PatientCategory.valueOf(categoryInput);

        if (category == PatientCategory.INPATIENT) {
            dataList.add(new Inpatient(id, firstName, lastName, age, gender, condition, category, "Unassigned", "Unassigned"));
        } else {
            dataList.add(new data(id, firstName, lastName, age, gender, condition, category));
        }


        System.out.println("Patient registered successfully!");

       }
    
    private static void searchPatient() {
        System.out.println("\n--- Search Patient ---");
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine();

        data patient = findPatientById(id);
        if (patient != null) {
            System.out.println("Patient Found:");
            patient.displayDetails();
        } else {
            System.out.println("Patient with ID " + id + " not found.");
        }
    }

    
    private static void updatePatient() {
        System.out.println("\n--- Update Patient Details ---");
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();

        data patient = findPatientById(id);
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Current details: " + patient);
        System.out.println("Leave field blank to keep current value.");

        System.out.print("Enter New First Name (" + patient.getFirstName() + "): ");
        String firstName = scanner.nextLine();
        if (!firstName.isBlank()) patient.setFirstName(firstName);

        System.out.print("Enter New Last Name (" + patient.getLastName() + "): ");
        String lastName = scanner.nextLine();
        if (!lastName.isBlank()) patient.setLastName(lastName);

        System.out.print("Enter New Age (" + patient.getAge() + "): ");
        String ageInput = scanner.nextLine();
        if (!ageInput.isBlank()) {
            patient.setAge(Integer.parseInt(ageInput));
        }

        System.out.print("Enter New Gender (" + patient.getGender() + "): ");
        String gender = scanner.nextLine();
        if (!gender.isBlank()) patient.setGender(gender);

        System.out.print("Enter New Medical Condition (" + patient.getMedicalCondition() + "): ");
        String condition = scanner.nextLine();
        if (!condition.isBlank()) patient.setMedicalCondition(condition);

        System.out.print("Enter New Category (INPATIENT, OUTPATIENT, EMERGENCY): ");
        String categoryInput = scanner.nextLine().toUpperCase();
           if (!categoryInput.isBlank()) {
        PatientCategory newCategory = PatientCategory.valueOf(categoryInput);
        patient.setPatientCategory(newCategory);
}
    }
    
    private static void deletePatient() {
        System.out.println("\n--- Delete Patient ---");
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();

        data patient = findPatientById(id);
        if (patient != null) {
            dataList.remove(patient);
            System.out.println("Patient removed successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    
    private static void displayAllPatients() {
        System.out.println("\n--- Registered Patients List ---");
        if (dataList.isEmpty()) {
            System.out.println("No patients currently registered.");
            return;
        }
        for (data p : dataList) {
            p.displayDetails();
        }
    }

    
    private static data findPatientById(String id) {
        for (data p : dataList) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
    
    private static void allocateBed() {
       System.out.println("\n--- Allocate Bed ---");
       System.out.print("Enter Patient ID: ");
    String id = scanner.nextLine();

    data patient = findPatientById(id);
    if (patient == null) {
        System.out.println("Error: Patient not found.");
        return;
    }

    
    if (patient.getPatientCategory() != PatientCategory.INPATIENT) {
        System.out.println("Request denied only Inpatients can be allocated beds. Current patient: " + patient.getPatientCategory());
        return;
    }

    
    if (bedOccupancy.containsValue(id)) {
        System.out.println("Error: This patient is already assigned to a bed.");
        return;
                
    }

    System.out.print("Enter Bed ID (e.g., B01): ");
    String bedId = scanner.nextLine().toUpperCase();

    
    if (!isValidBed(bedId)) {
        System.out.println("Error: Invalid Bed ID.");
        return;
    }
    if (bedOccupancy.containsKey(bedId)) {
        System.out.println("Error: Bed " + bedId + " is already occupied.");
        return;
    }

    bedOccupancy.put(bedId, id);
    System.out.println("Bed " + bedId + " successfully allocated to " + patient.getFirstName() + " " + patient.getLastName());
}

private static void releaseBed() {
    System.out.println("\n--- Release Bed ---");
    System.out.print("Enter Bed ID to release (e.g., B01): ");
    String bedId = scanner.nextLine().toUpperCase();

    if (!bedOccupancy.containsKey(bedId)) {
        System.out.println("Error: Bed is either invalid or already vacant.");
        return;
    }

    String patientId = bedOccupancy.remove(bedId);
    System.out.println("Bed " + bedId + " has been cleared. Patient ID " + patientId + " discharged.");
}

private static void displayWardLayout() {
    System.out.println("\n--- Complete Ward Layout (4x5) ---");
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            String bedId = wardBeds[i][j];
            if (bedOccupancy.containsKey(bedId)) {
                System.out.print("[OCCUPIED] "); 
            } else {
                System.out.print(bedId + " ");
            }
        }
        System.out.println();
    }
}

private static void availableBeds() {
    System.out.println("\n--- Available Beds ---");
    boolean full = true;
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            String bedId = wardBeds[i][j];
            if (!bedOccupancy.containsKey(bedId)) {
                System.out.print(bedId + " ");
                full = false;
            }
        }
    }
    if (full) System.out.print("No available beds left in the ward.");
    System.out.println();
}


private static void bedsOccupied() {
    System.out.println("\n--- Occupied Beds ---");
    if (bedOccupancy.isEmpty()) {
        System.out.println("No beds are currently occupied.");
        return;
    }
    bedOccupancy.forEach((bed, patientId) -> {
        data p = findPatientById(patientId);
        String name = (p != null) ? p.getFirstName() + " " + p.getLastName() : "Unknown";
        System.out.println("Bed: " + bed + " -> Patient: " + name + " (ID: " + patientId + ")");
    });
}


private static boolean isValidBed(String bedId) {
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            if (wardBeds[i][j].equals(bedId)) return true;
        }
    }
    return false;
}

private static void generateReports() {
    System.out.println(" ===SYSTEM REPORT DASHBOARD===");

 
    System.out.println("\n[1] ALL REGISTERED PATIENTS:");
    if (dataList.isEmpty()) {
        System.out.println("    No patients currently registered.");
    } else {
       for (data p : dataList) {
         System.out.print("    - ");
         p.displayDetails(); 
    }
    }

    System.out.println("\n[2] ALL AVAILABLE BEDS:");
    boolean spacesFound = false;
    System.out.print("    Beds: ");
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 5; j++) {
            String bedId = wardBeds[i][j];
            if (!bedOccupancy.containsKey(bedId)) {
                System.out.print(bedId + " ");
                spacesFound = true;
            }
        }
    }
    if (!spacesFound) System.out.print("None (Ward is fully booked)");
    System.out.println();

    System.out.println("\n[3] ALL OCCUPIED BEDS:");
    if (bedOccupancy.isEmpty()) {
        System.out.println("    No beds are currently occupied.");
    } else {
        bedOccupancy.forEach((bed, patientId) -> {
            data p = findPatientById(patientId);
            String name = (p != null) ? p.getFirstName() + " " + p.getLastName() : "Unknown";
            System.out.println("    - Bed " + bed + " -> Patient: " + name + " (ID: " + patientId + ")");
        });
    }

    int totalPatients = dataList.size();
    System.out.println("\n[4] TOTAL REGISTERED PATIENTS: " + totalPatients);

    int totalOccupiedBeds = bedOccupancy.size();
    System.out.println("[5] TOTAL OCCUPIED BEDS: " + totalOccupiedBeds + " / 20");

    double occupancyPercentage = ((double) totalOccupiedBeds / 20) * 100;
    System.out.printf("[6] WARD OCCUPANCY PERCENTAGE: %.2f%%\n", occupancyPercentage);

}


}
