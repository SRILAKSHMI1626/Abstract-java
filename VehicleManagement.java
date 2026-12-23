
package com.Abstract;

abstract class Vehicle {

    String modelName;
    String vehicleNumber;
    String company;

    Vehicle(String modelName, String vehicleNumber, String company) {

        this.modelName = modelName;
        this.vehicleNumber = vehicleNumber;
        this.company = company;
    }

    abstract String startEngine();

    String fuelType() {

        return "Petrol";
    }
}


class Car extends Vehicle {

    int numberOfDoors;
    boolean hasSunroof;

    Car(String modelName, String vehicleNumber, String company,
        int numberOfDoors, boolean hasSunroof) {

        super(modelName, vehicleNumber, company);

        this.numberOfDoors = numberOfDoors;
        this.hasSunroof = hasSunroof;
    }

    @Override
    String startEngine() {

        return "Starting engine with key ignition.";
    }
}


class Bike extends Vehicle {

    boolean hasSidecar;

    Bike(String modelName, String vehicleNumber, String company,
         boolean hasSidecar) {

        super(modelName, vehicleNumber, company);

        this.hasSidecar = hasSidecar;
    }

    @Override
    String startEngine() {

        return "Starting engine with kick-start.";
    }
}


class Truck extends Vehicle {

    int cargoCapacity;

    Truck(String modelName, String vehicleNumber, String company,
          int cargoCapacity) {

        super(modelName, vehicleNumber, company);

        this.cargoCapacity = cargoCapacity;
    }

    @Override
    String startEngine() {

        return "Starting engine with heavy-load warm-up.";
    }

    @Override
    String fuelType() {

        return "Diesel";
    }
}


public class VehicleManagement {

    public static void main(String[] args) {

        Vehicle car = new Car(
            "Toyota Camry",
            "ABC123",
            "Toyota",
            4,
            true
        );

        System.out.println(car.startEngine());
        System.out.println(car.fuelType());

        System.out.println();


        Vehicle bike = new Bike(
            "Yamaha R1",
            "XYZ789",
            "Yamaha",
            false
        );

        System.out.println(bike.startEngine());
        System.out.println(bike.fuelType());

        System.out.println();


        Vehicle truck = new Truck(
            "Volvo FH",
            "DEF456",
            "Volvo",
            20000
        );

        System.out.println(truck.startEngine());
        System.out.println(truck.fuelType());
    }
}
