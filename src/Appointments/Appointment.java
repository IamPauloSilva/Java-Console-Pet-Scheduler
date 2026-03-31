package Appointments;

import Enums.AppointmentType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicInteger;

public class Appointment {

    private static final AtomicInteger contador = new AtomicInteger(0);
    final int id;
    private AppointmentType type;
    private LocalDate date;
    private LocalTime time;
    private String notes;
    private int petId;

    public Appointment(AppointmentType type, LocalDate date, LocalTime time, String notes,int petId) {
        this.id = contador.incrementAndGet();
        this.type = type;
        this.date = date;
        this.time = time;
        this.notes = notes;
        this.petId = petId;

    }

    public Appointment (int id,AppointmentType type, LocalDate date, LocalTime time, String notes,int  petId) {
        this.id = id;
        this.type = type;
        this.date = date;
        this.time = time;
        this.notes = notes;
        this.petId = petId;

    }

    public int getId() {
        return id;
    }

    public AppointmentType getType() {
        return type;
    }
    public LocalDate getDate() {
        return date;
    }
    public LocalTime getTime() {
        return time;
    }
    public String getNotes() {
        return notes;
    }
    public void setType(AppointmentType type) {
        this.type = type;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public void setTime(LocalTime time) {
        this.time = time;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public void setPetId(int petId) {
        this.petId = petId;
    }
    public int getPetId() {
        return petId;
    }

    @Override
    public String toString() {
        return "Appointment [id=" + id + ", type=" + type + ", date=" + date + "," +
                " time=" + time + ", notes=" + notes + "]";
    }

}
