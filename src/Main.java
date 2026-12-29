import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Alice Brown", 29, "Flu", 5000);
        Patient p2 = new Patient("Bob Smith", 45, "Fracture", 12000);
        Patient p3 = new Patient();
        p3.setName("Clara Lee");
        p3.setAge(34);
        p3.setDiagnosis("Allergy");
        p3.addCharge(3000);

        Doctor d1 = new Doctor("Dr. House", 48, "Diagnostics", 180000);
        Doctor d2 = new Doctor("Dr. Wilson", 42, "Oncology", 160000);
        Doctor d3 = new Doctor();
        d3.setName("Dr. Foreman");
        d3.setAge(36);
        d3.setSpecialization("Neurology");
        d3.setSalary(150000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};
        Person[] people = {p1, p2, p3, d1, d2, d3};

        Department dep1 = new Department("Internal Medicine", new Doctor[]{d1, d2});
        Department dep2 = new Department("Neurology", new Doctor[]{d3});
        Department[] departments = {dep1, dep2};

        Appointment a1 = new Appointment(p1, d1, "2026-12-29", "10:00", "101");
        Appointment a2 = new Appointment(p2, d2, "2026-12-30", "14:30", "204");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "09:15", "305");
        Appointment[] appointments = {a1, a2, a3};

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1 - Display all patients");
            System.out.println("2 - Display all doctors");
            System.out.println("3 - Display departments and their doctors");
            System.out.println("4 - Display appointments and their details");
            System.out.println("5 - Find a person by ID");
            System.out.println("6 - Add a patient charge");
            System.out.println("7 - Pay a patient bill");
            System.out.println("8 - Update a doctor's specialization");
            System.out.println("0 - Exit");
            System.out.print("Choose option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                    break;
                case 2:
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                    break;
                case 3:
                    for (Department dep : departments) {
                        dep.displayInfo();
                    }
                    break;
                case 4:
                    for (Appointment app : appointments) {
                        app.displayInfo();
                    }
                    break;
                case 5: {
                    System.out.print("Enter person ID: ");
                    int id = readInt(scanner);
                    Person found = findPersonById(people, id);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Person not found.");
                    }
                    break;
                }
                case 6: {
                    System.out.print("Enter patient ID: ");
                    int id = readInt(scanner);
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }
                    System.out.print("Enter charge amount: ");
                    double amount = readDouble(scanner);
                    if (patient.addCharge(amount)) {
                        System.out.println("Charge added. New balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Operation rejected. Invalid amount.");
                    }
                    break;
                }
                case 7: {
                    System.out.print("Enter patient ID: ");
                    int id = readInt(scanner);
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }
                    System.out.print("Enter payment amount: ");
                    double amount = readDouble(scanner);
                    if (patient.payBill(amount)) {
                        System.out.println("Payment accepted. New balance: " + patient.getOutstandingBalance());
                    } else {
                        System.out.println("Operation rejected. Invalid amount or exceeds balance.");
                    }
                    break;
                }
                case 8: {
                    System.out.print("Enter doctor ID: ");
                    int id = readInt(scanner);
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Doctor not found.");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    String spec = scanner.nextLine();
                    if (doctor.setSpecialization(spec)) {
                        System.out.println("Specialization updated.");
                    } else {
                        System.out.println("Invalid specialization. Value unchanged.");
                    }
                    break;
                }
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid menu option.");
            }
        }
        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}