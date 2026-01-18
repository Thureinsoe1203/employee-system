package com.thurein.oop;

public class Employee extends Person implements Workable{

    private String emplyeeId;
    private double salary;

    public Employee(String name, int age, String emplyeeId, double salary) {
        super(name, age);
        this.emplyeeId = emplyeeId;
        this.salary = salary;
    }

    public void showEmployeeInfo() {
        System.out.println(
                "ID: " + emplyeeId +
                        ", Name: " + getName() +
                        ", Age: " + getAge() +
                        ", Salary: " + salary
        );
    }

    @Override
    public void introduce(){
        System.out.println(
                "Employee " + emplyeeId +
                        ": " + getName() +
                        ", Age " + getAge() +
                        ", Salary " + salary
        );
    }

    @Override
    public void work() {
        System.out.println(getName() + " is coding Java.");
    }
}
