import Appointments.Appointment;
import Enums.AppointmentType;
import Pet.Pet;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Pet> pets = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    // ADD PET
    public static void addPet() {
        System.out.print("Enter Pet Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Pet Species: ");
        String species = scanner.nextLine();

        System.out.print("Enter Pet Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();

        System.out.print("Enter Contact: ");
        String contactInfo = scanner.nextLine();

        Pet pet = new Pet(name, species, age, ownerName, contactInfo);
        pets.add(pet);

        System.out.println("Pet added successfully!");
    }

    // ADD APPOINTMENT
    public static void addAppointment() {

        if (pets.isEmpty()) {
            System.out.println("No pets available!");
            return;
        }

        displayPets();

        System.out.print("Enter Pet ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Pet selected = null;

        for (Pet p : pets) {
            if (p.getId() == id) {
                selected = p;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Invalid Pet ID!");
            return;
        }

        System.out.print("Type (VET_VISIT / VACCINATION / GROOMING): ");
        AppointmentType type;

        try {
            type = AppointmentType.valueOf(scanner.nextLine().toUpperCase());
        } catch (Exception e) {
            System.out.println("Invalid type!");
            return;
        }

        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Time (HH:MM): ");
        LocalTime time = LocalTime.parse(scanner.nextLine());

        System.out.print("Notes: ");
        String notes = scanner.nextLine();

        Appointment appointment = new Appointment(type, date, time, notes,id);

        appointments.add(appointment);
        selected.addAppointment(appointment);

        System.out.println("Appointment added!");
    }

    // DISPLAY PETS
    public static void displayPets() {
        for (Pet pet : pets) {
            System.out.println(pet.getId() + " - " + pet.getName());
        }
    }

    // SAVE PETS
    public static void storePets() {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            PrintWriter writer = new PrintWriter("data/pets.csv");

            for (Pet p : pets) {
                writer.println(p.getId() + "," +
                        p.getName() + "," +
                        p.getSpecies() + "," +
                        p.getAge() + "," +
                        p.getOwnerName() + "," +
                        p.getContactInfo() + "," +
                        p.getRegisterDate());
            }

            writer.close();
            System.out.println("Pets saved!");

        } catch (Exception e) {
            System.out.println("Error saving pets.");
            e.printStackTrace();
        }
    }

    //Load pets
    public static void loadPets() {
        pets.clear();

        File file = new File("data/pets.csv");

        if (!file.exists()) {
            System.out.println("Nenhum ficheiro de pets encontrado.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] dados = linha.split(",");

                if (dados.length == 7) {
                    int id = Integer.parseInt(dados[0]);
                    String nome = dados[1];
                    String especie = dados[2];
                    int idade = Integer.parseInt(dados[3]);
                    String dono = dados[4];
                    String contacto = dados[5];
                    LocalDateTime date = LocalDateTime.parse(dados[6]);

                    Pet p = new Pet(id,nome, especie, idade, dono, contacto,date);
                    pets.add(p);
                }
            }
            System.out.println("Pets carregados com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao carregar pets: " + e.getMessage());
        }

    }

    //SAVE ALL DATA
    public static void saveAllData() {

        // SAVE PETS
        try (PrintWriter writer = new PrintWriter("pets.csv")) {
            for (Pet p : pets) {
                writer.println(p.getId() + "," + p.getName() + "," + p.getSpecies() + "," +
                        p.getAge() + "," + p.getOwnerName() + "," + p.getContactInfo() + "," +
                        p.getRegisterDate());
            }
            System.out.println("Pets saved!");
        } catch (Exception e) {
            System.out.println("Error saving pets: " + e.getMessage());
        }

        // SAVE APPOINTMENTS
        try (PrintWriter writer = new PrintWriter("appointments.csv")) {
            for (Pet p : pets) {
                for (Appointment ap : p.getAppointments()) {
                    writer.println(ap.getId() + "," + ap.getType() + "," +
                            ap.getDate() + "," + ap.getTime() + "," +
                            ap.getNotes() + "," + p.getId());
                }
            }
            System.out.println("Appointments saved!");
        } catch (Exception e) {
            System.out.println("Error saving appointments: " + e.getMessage());
        }
    }

    public static void displayAllData() {

        // 1️⃣ ALL PETS
        System.out.println("\n--- ALL REGISTERED PETS ---");
        for (Pet p : pets) {
            System.out.println(p.getId() + " - " + p.getName() + " (" + p.getSpecies() + ")");
        }

        // 2️⃣ APPOINTMENTS FOR SPECIFIC PET
        System.out.print("\nEnter Pet ID to view appointments: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Pet selected = null;
        for (Pet p : pets) {
            if (p.getId() == id) {
                selected = p;
                break;
            }
        }

        if (selected != null) {
            System.out.println("\n--- APPOINTMENTS FOR " + selected.getName() + " ---");
            for (Appointment ap : selected.getAppointments()) {
                System.out.println(ap);
            }
        } else {
            System.out.println("Pet not found!");
        }

        // 3️⃣ UPCOMING APPOINTMENTS
        System.out.println("\n--- UPCOMING APPOINTMENTS ---");
        LocalDateTime now = LocalDateTime.now();

        for (Pet p : pets) {
            for (Appointment ap : p.getAppointments()) {
                LocalDateTime dt = LocalDateTime.of(ap.getDate(), ap.getTime());
                if (dt.isAfter(now)) {
                    System.out.println(p.getName() + " -> " + ap);
                }
            }
        }

        // 4️⃣ PAST APPOINTMENTS
        System.out.println("\n--- PAST APPOINTMENTS ---");

        for (Pet p : pets) {
            System.out.println("\n" + p.getName());

            for (Appointment ap : p.getAppointments()) {
                LocalDateTime dt = LocalDateTime.of(ap.getDate(), ap.getTime());
                if (dt.isBefore(now)) {
                    System.out.println(ap);
                }
            }
        }
    }

    // SAVE APPOINTMENTS
    public static void storeAppointments() {

        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            PrintWriter writer = new PrintWriter("data/appointments.csv");

            for (Appointment ap : appointments) {
                writer.println(ap.getId() + "," +
                        ap.getType() + "," +
                        ap.getDate() + "," +
                        ap.getTime() + "," +
                        ap.getNotes().replace(",", ";") + "," +
                        ap.getPetId());
            }

            writer.close();
            System.out.println("Appointments saved!");

        } catch (Exception e) {
            System.out.println("Error saving appointments.");
            e.printStackTrace();
        }
    }

    //Load Appointments
    public static void loadAppointments() {

        appointments.clear();

        try (Scanner scanner = new Scanner(new File("data/appointments.csv"))) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 6) {

                    int id = Integer.parseInt(data[0]);
                    AppointmentType type = AppointmentType.valueOf(data[1]);
                    LocalDate date = LocalDate.parse(data[2]);
                    LocalTime time = LocalTime.parse(data[3]);
                    String notes = data[4];
                    int petId = Integer.parseInt(data[5]);

                    Appointment ap = new Appointment(id, type, date, time, notes, petId);
                    appointments.add(ap);

                    // 🔗 ASSOCIAR AO PET CORRETO
                    for (Pet p : pets) {
                        if (p.getId() == petId) {
                            p.addAppointment(ap);
                            break;
                        }
                    }
                }
            }

            System.out.println("Appointments loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("No saved appointments found.");
        } catch (Exception e) {
            System.out.println("Error loading appointments: " + e.getMessage());
        }
    }

    // GENERATE REPORTS
    public static void generateReports() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneWeekLater = now.plusWeeks(1);
        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);

        System.out.println("\n--- PETS WITH UPCOMING APPOINTMENTS IN THE NEXT WEEK ---");
        for (Pet p : pets) {
            boolean hasUpcoming = false;
            for (Appointment ap : p.getAppointments()) {
                LocalDateTime apDateTime = LocalDateTime.of(ap.getDate(), ap.getTime());
                if (apDateTime.isAfter(now) && apDateTime.isBefore(oneWeekLater)) {
                    if (!hasUpcoming) {
                        System.out.println(p.getName() + " (" + p.getSpecies() + ")");
                        hasUpcoming = true;
                    }
                    System.out.println("  -> " + ap);
                }
            }
        }

        System.out.println("\n--- PETS OVERDUE FOR VET VISIT (NO VET VISIT IN LAST 6 MONTHS) ---");
        for (Pet p : pets) {
            LocalDate lastVetVisit = null;

            for (Appointment ap : p.getAppointments()) {
                if (ap.getType() == AppointmentType.VET_VISIT) {
                    if (lastVetVisit == null || ap.getDate().isAfter(lastVetVisit)) {
                        lastVetVisit = ap.getDate();
                    }
                }
            }

            if (lastVetVisit == null || lastVetVisit.isBefore(sixMonthsAgo)) {
                System.out.println(p.getName() + " (" + p.getSpecies() + ") - Last vet visit: " +
                        (lastVetVisit == null ? "Never" : lastVetVisit));
            }
        }
    }

    public static void main(String[] args) {

        loadPets();
        loadAppointments();

        int option;

        do {
            System.out.println("\n===== PET MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Pet");
            System.out.println("2. Add Appointment");
            System.out.println("3. Save Data");
            System.out.println("4. Display data");
            System.out.println("5. Generate Reports");
            System.out.println("0. Exit");

            System.out.print("Option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addPet();
                    break;
                case 2:
                    addAppointment();
                    break;
                case 3:
                    saveAllData();
                    break;
                case 4:
                    displayAllData();
                    break;
                case 5 :
                    generateReports();
                    break;
                case 0:
                    storePets();
                    storeAppointments();
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }

        } while (option != 0);
    }
}