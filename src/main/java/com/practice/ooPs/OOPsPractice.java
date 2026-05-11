package com.practice.ooPs;

public class OOPsPractice {

    // 1. Encapsulation Example
    // Hiding internal state and requiring all interaction to be performed through an object's methods.
    public static class BankAccount {
        private double balance;

        public BankAccount(double initialBalance) {
            if (initialBalance > 0) {
                this.balance = initialBalance;
            }
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    // 2. Inheritance and Polymorphism Example
    // Creating specialized classes based on more general classes, and overriding behavior.
    public static class Animal {
        public String makeSound() {
            return "Some generic animal sound";
        }
    }

    public static class Dog extends Animal {
        @Override
        public String makeSound() {
            return "Woof!";
        }
    }

    // 3. Abstraction Example
    // Defining templates (interfaces/abstract classes) that enforce a contract for subclasses.
    public interface Shape {
        double calculateArea();
    }

    public static class Circle implements Shape {
        private double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            return Math.PI * radius * radius;
        }
    }

    // Method to demonstrate these OOPs concepts
    public static void demonstrateOOPs() {
        System.out.println("1. Encapsulation: Bank Account");
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        System.out.println("   Balance after deposit: $" + account.getBalance());

        System.out.println("2. Polymorphism: Animal Sounds");
        Animal genericAnimal = new Animal();
        Animal myDog = new Dog(); // Polymorphism
        System.out.println("   Generic Animal says: " + genericAnimal.makeSound());
        System.out.println("   Dog says: " + myDog.makeSound());

        System.out.println("3. Abstraction: Shape Area");
        Shape myCircle = new Circle(5.0); // Abstraction
        System.out.println("   Circle area (radius 5): " + String.format("%.2f", myCircle.calculateArea()));
    }
}
