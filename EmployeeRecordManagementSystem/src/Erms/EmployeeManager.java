package Erms;

import java.io.*;
import java.util.*;

public class EmployeeManager {

    private ArrayList<Employee> list = new ArrayList<>();
    private static final String FILE_NAME = "Employeedata.txt";

    // ===========================
    // Load Employees From File
    // ===========================
    
    public void loadEmployees() {
    	list.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 4) {
                    Employee emp = new Employee(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            Double.parseDouble(data[3])
                    );
                    list.add(emp);
                }
            }
        } catch (Exception e) {
            System.out.println("Error Loading Employees.");
        }
    }

    // ===========================
    // Save Employees To File
    // ===========================
    public void saveEmployees() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : list) {
                bw.write(e.toFileString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error Saving Employees.");
        }
    }

    // ===========================
    // Add Employee
    // ===========================
    public void addEmployee(Scanner sc) {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        for (Employee e : list) {
            if (e.getId() == id) {
                System.out.println("Employee ID Already Exists.");
                return;
            }
        }

        System.out.print("Enter Employee Name : ");
        String name = sc.next();
        if(name.trim().isEmpty()){
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter Department : ");
        String dept = sc.next();

        System.out.print("Enter Salary : ");
        double salary = sc.nextDouble();

        if (salary < 0) {
            System.out.println("Salary Cannot Be Negative.");
            return;
        }

        Employee emp = new Employee(id, name, dept, salary);
        list.add(emp);
        saveEmployees();
        System.out.println("Employee Added Successfully.");
    }

    // ===========================
    // Search By ID
    // ===========================
    public void searchById(Scanner sc) {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        for (Employee e : list) {
            if (e.getId() == id) {
                System.out.println("\n----------------------------------------------");
                System.out.println("ID Name Department Salary");
                System.out.println("----------------------------------------------");
                System.out.println(e);
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    // ===========================
    // Search By Name
    // ===========================
    public void searchByName(Scanner sc) {
        System.out.print("Enter Employee Name : ");
        String name = sc.next();

        boolean found = false;
        for (Employee e : list) {
            if (e.getName().equalsIgnoreCase(name)) {
                if (!found) {
                    System.out.println("----------------------------------------------");
                    System.out.println("ID Name Department Salary");
                    System.out.println("----------------------------------------------");
                    found = true;
                }
                System.out.println(e);
            }
        }
        if (!found) {
            System.out.println("Employee Not Found.");
        }
    }

    // ===========================
    // Update Employee
    // ===========================
    public void updateEmployee(Scanner sc) {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        for (Employee e : list) {
            if (e.getId() == id) {
                System.out.print("Enter New Name : ");
                e.setName(sc.next());
                
             
                System.out.print("Enter New Department : ");
                e.setDepartment(sc.next());

                System.out.print("Enter New Salary : ");
                double salary = sc.nextDouble();

                if (salary < 0) {
                    System.out.println("Salary Cannot Be Negative.");
                    return;
                }

                e.setSalary(salary);
                saveEmployees();
                System.out.println("Employee Updated Successfully.");
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    // ===========================
    // Delete Employee
    // ===========================
    public void deleteEmployee(Scanner sc) {
        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        Iterator<Employee> it = list.iterator();
        while (it.hasNext()) {
            Employee e = it.next();
            if (e.getId() == id) {
                it.remove();
                saveEmployees();
                System.out.println("Employee Deleted Successfully.");
                return;
            }
        }
        System.out.println("Employee Not Found.");
    }

    // ===========================
    // Display Employees
    // ===========================
    public void displayEmployees() {

        if (list.isEmpty()) {
            System.out.println("No Employee Records.");
            return;
        }

        Collections.sort(list, Comparator.comparingInt(Employee::getId));

        System.out.println("\n==============================================================");
        System.out.printf("%-10s %-20s %-20s %-10s\n",
                "ID","NAME","DEPARTMENT","SALARY");
        System.out.println("==============================================================");

        for(Employee e:list){
            System.out.println(e);
        }

        System.out.println("==============================================================");
    }

    // ===========================
    // Sort By ID
    // ===========================
    public void sortById() {
        Collections.sort(list, Comparator.comparingInt(Employee::getId));
        System.out.println("Employees Sorted By ID.");
        displayEmployees();
    }

    // ===========================
    // Sort By Name
    // ===========================
    public void sortByName() {
        Collections.sort(list, Comparator.comparing(Employee::getName));
        System.out.println("Employees Sorted By Name.");
        displayEmployees();
    }

    // ===========================
    // Sort By Salary
    // ===========================
    public void sortBySalary() {
        Collections.sort(list, Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Employees Sorted By Salary.");
        displayEmployees();
    }

    // ===========================
    // Search By Department
    // ===========================
    public void searchByDepartment(Scanner sc) {
        System.out.print("Enter Department : ");
        String dept = sc.next();

        boolean found = false;
        System.out.println("\n==============================================================");
        System.out.printf("%-10s %-20s %-20s %-10s\n", "ID", "NAME", "DEPARTMENT", "SALARY");
        System.out.println("==============================================================");

        for (Employee e : list) {
            if (e.getDepartment().equalsIgnoreCase(dept)) {
                System.out.println(e);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Employees Found.");
        }
        System.out.println("==============================================================");
    }

    // ===========================
    // Salary Report
    // ===========================
    public void salaryReport() {
        if (list.isEmpty()) {
            System.out.println("No Employee Records.");
            return;
        }

        double highest = list.get(0).getSalary();
        double lowest = list.get(0).getSalary();
        double total = 0;
        Employee highEmp = list.get(0);
        Employee lowEmp = list.get(0);

        for (Employee e : list) {
            total += e.getSalary();
            if (e.getSalary() > highest) {
                highest = e.getSalary();
                highEmp = e;
            }
            if (e.getSalary() < lowest) {
                lowest = e.getSalary();
                lowEmp = e;
            }
        }

        double average = total / list.size();

        System.out.println("\n========== Salary Report ==========");
        System.out.println("Highest Salary : " + highest + " (" + highEmp.getName() + ")");
        System.out.println("Lowest Salary : " + lowest + " (" + lowEmp.getName() + ")");
        System.out.printf("Average Salary : %.2f%n", average);
        System.out.println("Total Salary : " + total);
        System.out.println("===================================");
    }

    // ===========================
    // Employee Count
    // ===========================
    public void employeeCount() {
        System.out.println("Total Employees : " + list.size());
    }
}