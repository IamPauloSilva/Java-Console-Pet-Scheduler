package Pet;

import Appointments.Appointment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class Pet {
    final int id;
    private static final AtomicInteger contador = new AtomicInteger(0);
    private String name;
    private String species;
    private int age;
    private String ownerName;
    private String contactInfo;
    private LocalDateTime registerDate;
    private ArrayList<Appointment> appointments;

    public Pet(String name, String species, int age, String ownerName, String contactInfo) {
        this.id = contador.incrementAndGet();
        this.name = name;
        this.species = species;
        this.age = age;
        this.ownerName = ownerName;
        this.contactInfo = contactInfo;
        this.registerDate = LocalDateTime.now();
        this.appointments = new ArrayList<>();
    }

    //loader Constructor
    public Pet(int id,String name, String species, int age, String ownerName, String contactInfo, LocalDateTime registerDate) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.age = age;
        this.ownerName = ownerName;
        this.contactInfo = contactInfo;
        this.registerDate = registerDate;
        this.appointments = new ArrayList<>();
    }


    public int getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSpecies() {
        return this.species;
    }
    public void setSpecies(String species) {
        this.species = species;
    }
    public int getAge() {
        return this.age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getOwnerName() {
        return this.ownerName;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    public String getContactInfo() {
        return this.contactInfo;
    }
    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
    public LocalDateTime getRegisterDate() {
        return this.registerDate;
    }
    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }
    public void addAppointment(Appointment appointment) {
        this.appointments.add(appointment);
    }


}
