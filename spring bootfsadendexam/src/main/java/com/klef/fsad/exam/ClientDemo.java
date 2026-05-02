package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {
        try (SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory()) {
            Vehicle vehicle = readVehicleDetails();
            int generatedId = insertVehicle(sessionFactory, vehicle);
            displayVehicle(sessionFactory, generatedId);
        }
    }

    private static Vehicle readVehicleDetails() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter vehicle name: ");
        String vehicleName = scanner.nextLine().trim();
        if (vehicleName.isEmpty()) {
            vehicleName = "Pranathi Vehicle";
        }

        System.out.print("Enter vehicle description: ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) {
            description = "Vehicle record inserted using Hibernate";
        }

        System.out.print("Enter vehicle date (yyyy-mm-dd): ");
        String dateInput = scanner.nextLine().trim();
        LocalDate vehicleDate = dateInput.isEmpty() ? LocalDate.now() : LocalDate.parse(dateInput);

        System.out.print("Enter vehicle status: ");
        String status = scanner.nextLine().trim();
        if (status.isEmpty()) {
            status = "Active";
        }

        System.out.print("Enter vehicle type: ");
        String vehicleType = scanner.nextLine().trim();
        if (vehicleType.isEmpty()) {
            vehicleType = "Car";
        }

        System.out.print("Enter vehicle price: ");
        String priceInput = scanner.nextLine().trim();
        double price = priceInput.isEmpty() ? 0.0 : Double.parseDouble(priceInput);

        return new Vehicle(vehicleName, description, vehicleDate, status, vehicleType, price);
    }

    private static int insertVehicle(SessionFactory sessionFactory, Vehicle vehicle) {
        Transaction transaction = null;
        int vehicleId;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            vehicleId = (Integer) session.save(vehicle);
            transaction.commit();
            System.out.println("Inserted vehicle with ID: " + vehicleId);
        } catch (RuntimeException exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw exception;
        }

        return vehicleId;
    }

    private static void updateVehicle(SessionFactory sessionFactory, int id, String newName, String newStatus) {
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            Vehicle vehicle = session.get(Vehicle.class, id);
            if (vehicle != null) {
                vehicle.setName(newName);
                vehicle.setStatus(newStatus);
                session.update(vehicle);
                System.out.println("Updated vehicle with ID: " + id);
            } else {
                System.out.println("Vehicle not found with ID: " + id);
            }

            transaction.commit();
        } catch (RuntimeException exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw exception;
        }
    }

    private static void displayVehicle(SessionFactory sessionFactory, int id) {
        try (Session session = sessionFactory.openSession()) {
            Vehicle vehicle = session.get(Vehicle.class, id);
            System.out.println("Vehicle details: " + vehicle);
        }
    }
}
