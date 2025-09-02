// Base class
class Vehicle {
    void display() {
        System.out.println("This is a vehicle");
    }
}

// Subclass 1 (Single Inheritance)
class Car extends Vehicle {
    void carDetails() {
        System.out.println("Car is a vehicle with 4 wheels");
    }
}

// Interface 1
interface Electric {
    void electricVehicle();
}

// Interface 2 (extends another interface) — Multilevel Inheritance in interfaces
interface Autonomous extends Electric {
    void selfDriving();
}

// Subclass 2 implementing interfaces (Multiple inheritance with interfaces)
class Tesla extends Car implements Autonomous {
    @Override
    public void electricVehicle() {
        System.out.println("Tesla is an electric vehicle");
    }

    @Override
    public void selfDriving() {
        System.out.println("Tesla supports autonomous driving");
    }
}

// Main class
public class HybridInheritanceExample {
    public static void main(String[] args) {
        Tesla myTesla = new Tesla();
        myTesla.display();           // From Vehicle (grandparent class)
        myTesla.carDetails();        // From Car (parent class)
        myTesla.electricVehicle();   // From Electric interface
        myTesla.selfDriving();       // From Autonomous interface
    }
}
