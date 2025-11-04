package latihan3;

import java.util.ArrayList;
import java.util.List;

// Abstract class Vehicle
abstract class Vehicle {
    protected String name;
    protected double dailyRate; // Harga per hari
    protected boolean isUnderMaintenance;

    public Vehicle(String name, double dailyRate) {
        this.name = name;
        this.dailyRate = dailyRate;
        this.isUnderMaintenance = false;
    }

    public abstract void displayInfo();

    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }

    public boolean isAvailable() {
        return !isUnderMaintenance;
    }

    public void setUnderMaintenance(boolean underMaintenance) {
        isUnderMaintenance = underMaintenance;
    }

    public String getName() {
        return name;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public abstract String getType(); // Untuk grouping report
}

// Subclass Car
class Car extends Vehicle {
    public Car(String name, double dailyRate) {
        super(name, dailyRate);
    }

    @Override
    public void displayInfo() {
        System.out.println("Kendaraan: " + name + " (Mobil)");
        System.out.println("Biaya per hari: Rp " + String.format("%,.0f", dailyRate));
        System.out.println("Status: " + (isAvailable() ? "Available" : "Under Maintenance"));
        System.out.println();
    }

    @Override
    public String getType() {
        return "Mobil";
    }
}

// Subclass Motorcycle
class Motorcycle extends Vehicle {
    private String type; // e.g., "matic" or "manual"

    public Motorcycle(String name, double dailyRate, String type) {
        super(name, dailyRate);
        this.type = type;
    }

    @Override
    public void displayInfo() {
        System.out.println("Kendaraan: " + name + " (Motor - " + type + ")");
        System.out.println("Biaya per hari: Rp " + String.format("%,.0f", dailyRate));
        System.out.println("Status: " + (isAvailable() ? "Available" : "Under Maintenance"));
        System.out.println();
    }

    @Override
    public String getType() {
        return "Motor";
    }

    public String getMotorType() {
        return type;
    }
}

// Class Rental
class Rental {
    private String customerName;
    private Vehicle vehicle;
    private int days;
    private double totalCost;

    public Rental(String customerName, Vehicle vehicle, int days) {
        this.customerName = customerName;
        this.vehicle = vehicle;
        this.days = days;
        this.totalCost = vehicle.calculateRentalCost(days);
    }

    public void displayRentalDetails() {
        System.out.println("Rental untuk: " + customerName);
        System.out.println("Kendaraan: " + vehicle.getName() + " (" + vehicle.getType() + ")");
        System.out.println("Durasi: " + days + " hari");
        System.out.println("Biaya per hari: Rp " + String.format("%,.0f", vehicle.getDailyRate()));
        System.out.println("Total biaya: Rp " + String.format("%,.0f", totalCost));
        System.out.println();
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getVehicleType() {
        return vehicle.getType();
    }
}

public class VehicleManagementSystem {
    private static List<Vehicle> fleet = new ArrayList<>();
    private static List<Rental> rentalHistory = new ArrayList<>();

    public static void main(String[] args) {
        /*
         * REAL-WORLD PROJECT: Vehicle Rental Management System
         *
         * Deskripsi: Sistem untuk mengelola rental kendaraan dengan berbagai
         * tipe kendaraan dan perhitungan biaya rental yang berbeda.
         */

        // ===== SETUP RENTAL SYSTEM =====
        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");

        // Latihan 1: Create vehicle fleet
        // - Buat 3 Mobil: Toyota Avanza, Honda Jazz, Suzuki Ertiga
        // - Buat 2 Motor: Honda Beat, Yamaha NMAX
        // - Set harga rental per hari untuk masing-masing

        // Ekspektasi Output:
        // Fleet created: 5 vehicles
        fleet.add(new Car("Toyota Avanza", 300000));
        fleet.add(new Car("Honda Jazz", 350000));
        fleet.add(new Car("Suzuki Ertiga", 320000));
        fleet.add(new Motorcycle("Honda Beat", 50000, "matic"));
        fleet.add(new Motorcycle("Yamaha NMAX", 80000, "matic"));
        System.out.println("Fleet created: " + fleet.size() + " vehicles\n");

        // Latihan 2: Display all vehicles
        // - Loop semua kendaraan
        // - Display info lengkap masing-masing

        // Ekspektasi Output:
        // [Info detail untuk setiap kendaraan]
        System.out.println("=== ALL VEHICLES ===");
        for (Vehicle v : fleet) {
            v.displayInfo();
        }

        // Latihan 3: Rent a vehicle
        // - Customer "Andi" rental Toyota Avanza selama 3 hari
        // - Calculate total biaya
        // - Display rental details

        // Ekspektasi Output:
        // Rental untuk: Andi
        // Kendaraan: Toyota Avanza (Mobil)
        // Durasi: 3 hari
        // Biaya per hari: Rp 300,000
        // Total biaya: Rp 900,000
        Vehicle toyotaAvanza = fleet.get(0); // Toyota Avanza
        Rental rental1 = new Rental("Andi", toyotaAvanza, 3);
        rentalHistory.add(rental1);
        rental1.displayRentalDetails();

        // Latihan 4: Calculate monthly revenue
        // - Rent beberapa kendaraan
        // - Calculate total revenue bulan ini

        // Ekspektasi Output:
        // Total revenue bulan ini: Rp 5,400,000
        // Tambah beberapa rental lagi untuk simulasi
        Rental rental2 = new Rental("Budi", fleet.get(1), 5); // Honda Jazz, 5 hari
        Rental rental3 = new Rental("Cici", fleet.get(2), 4); // Suzuki Ertiga, 4 hari
        Rental rental4 = new Rental("Dedi", fleet.get(3), 2); // Honda Beat, 2 hari
        Rental rental5 = new Rental("Eka", fleet.get(4), 3); // Yamaha NMAX, 3 hari
        rentalHistory.add(rental2);
        rentalHistory.add(rental3);
        rentalHistory.add(rental4);
        rentalHistory.add(rental5);

        double totalRevenue = 0;
        for (Rental r : rentalHistory) {
            totalRevenue += r.getTotalCost();
        }
        System.out.println("Total revenue bulan ini: Rp " + String.format("%,.0f", totalRevenue) + "\n");

        // Latihan 5: Vehicle maintenance
        // - Mark beberapa kendaraan sebagai "under maintenance"
        // - Display available vehicles only

        // Ekspektasi Output:
        // Available vehicles: 3
        // Under maintenance: 2
        fleet.get(0).setUnderMaintenance(true); // Toyota Avanza
        fleet.get(3).setUnderMaintenance(true); // Honda Beat

        int availableCount = 0;
        int maintenanceCount = 0;
        for (Vehicle v : fleet) {
            if (v.isAvailable()) {
                availableCount++;
            } else {
                maintenanceCount++;
            }
        }
        System.out.println("Available vehicles: " + availableCount);
        System.out.println("Under maintenance: " + maintenanceCount + "\n");

        // Latihan 6: Find vehicles by criteria
        // - Find all Mobil dengan harga < Rp 350,000/hari
        // - Find all Motor jenis "matic"

        // Ekspektasi Output:
        // Found 2 Mobil sesuai kriteria
        // Found 1 Motor matic
        List<Vehicle> cheapCars = new ArrayList<>();
        List<Motorcycle> maticMotors = new ArrayList<>();
        for (Vehicle v : fleet) {
            if (v instanceof Car && v.getDailyRate() < 350000) {
                cheapCars.add(v);
            } else if (v instanceof Motorcycle && ((Motorcycle) v).getMotorType().equals("matic")) {
                maticMotors.add((Motorcycle) v);
            }
        }
        System.out.println("Found " + cheapCars.size() + " Mobil sesuai kriteria");
        System.out.println("Found " + maticMotors.size() + " Motor matic\n");

        // Latihan 7: Generate rental report
        // - Display summary rental bulan ini
        // - Group by vehicle type
        // - Show total revenue per type

        // Ekspektasi Output:
        // === RENTAL REPORT ===
        // Mobil: 15 rentals, Rp 4,200,000
        // Motor: 8 rentals, Rp 1,200,000
        // Total: Rp 5,400,000
        System.out.println("=== RENTAL REPORT ===");
        int mobilRentals = 0;
        double mobilRevenue = 0;
        int motorRentals = 0;
        double motorRevenue = 0;
        for (Rental r : rentalHistory) {
            if (r.getVehicleType().equals("Mobil")) {
                mobilRentals++;
                mobilRevenue += r.getTotalCost();
            } else if (r.getVehicleType().equals("Motor")) {
                motorRentals++;
                motorRevenue += r.getTotalCost();
            }
        }
        System.out.println("Mobil: " + mobilRentals + " rentals, Rp " + String.format("%,.0f", mobilRevenue));
        System.out.println("Motor: " + motorRentals + " rentals, Rp " + String.format("%,.0f", motorRevenue));
        System.out.println("Total: Rp " + String.format("%,.0f", totalRevenue));
    }
}
