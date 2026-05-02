package com.klef.fsad.exam;

import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "vehicle")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "vehicle_date")
    private LocalDate date;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;

    @Column(name = "price")
    private double price;

    public Vehicle() {
    }

    public Vehicle(String name, String description, LocalDate date, String status, String vehicleType, double price) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.vehicleType = vehicleType;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Vehicle{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", description='" + description + '\''
                + ", date=" + date
                + ", status='" + status + '\''
                + ", vehicleType='" + vehicleType + '\''
                + ", price=" + price
                + '}';
    }
}
