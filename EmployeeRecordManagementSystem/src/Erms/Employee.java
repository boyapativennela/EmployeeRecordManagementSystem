package Erms;

public class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Display Employee Details
    @Override
    public String toString() {
        return String.format("%-10d %-20s %-20s %-10.2f",
                id, name, department, salary);
    }

    // Save Employee to File
    public String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }
}