package Erms;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        manager.loadEmployees();

        while (true) {

            System.out.println("\n=======================================");
            System.out.println(" EMPLOYEE RECORD MANAGEMENT SYSTEM");
            System.out.println("=======================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee by ID");
            System.out.println("3. Search Employee by Name");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display All Employees");
            System.out.println("7. Sort Employees by ID");
            System.out.println("8. Sort Employees by Name");
            System.out.println("9. Sort Employees by Salary");
            System.out.println("10. Search by Department");
            System.out.println("11. Salary Report");
            System.out.println("12. Employee Count");
            System.out.println("13. Exit");
            System.out.print("Enter Your Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    manager.addEmployee(sc);
                    break;

                case 2:
                    manager.searchById(sc);
                    break;

                case 3:
                    manager.searchByName(sc);
                    break;

                case 4:
                    manager.updateEmployee(sc);
                    break;

                case 5:
                    manager.deleteEmployee(sc);
                    break;

                case 6:
                    manager.displayEmployees();
                    break;

                case 7:
                    manager.sortById();
                    break;

                case 8:
                    manager.sortByName();
                    break;

                case 9:
                    manager.sortBySalary();
                    break;

                case 10:
                    manager.searchByDepartment(sc);
                    break;

                case 11:
                    manager.salaryReport();
                    break;

                case 12:
                    manager.employeeCount();
                    break;

                case 13:
                    manager.saveEmployees();
                    System.out.println("\nThank You!");
                    System.out.println("Employee Records Saved Successfully.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }
    }
}