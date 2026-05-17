package com.krishna;

import java.util.ArrayList;
import java.util.Scanner;

public class BankEmployeeMain {

	public static void main(String[] args) {
		

		        ArrayList<ModelBankApplication> employees = new ArrayList<>();

		        Scanner sc = new Scanner(System.in);

		        while (true) {

		            System.out.println("\n===== Employee Management System =====");
		            System.out.println("1. Add Employee");
		            System.out.println("2. View Employees");
		            System.out.println("3. Search Employee");
		            System.out.println("4. Update Employee");
		            System.out.println("5. Delete Employee");
		            System.out.println("6. Exit");

		            System.out.print("Enter your choice: ");
		            int choice = sc.nextInt();

		            switch (choice) {

		                // ADD EMPLOYEE
		                case 1:

		                    System.out.print("Enter ID: ");
		                    int id = sc.nextInt();

		                    sc.nextLine();

		                    System.out.print("Enter Name: ");
		                    String name = sc.nextLine();

		                    System.out.print("Enter Salary: ");
		                    double salary = sc.nextDouble();

		                    employees.add(new ModelBankApplication(id, name, salary));

		                    System.out.println("Employee Added Successfully");
		                    break;

		                // VIEW EMPLOYEES
		                case 2:

		                    if (employees.isEmpty()) {
		                        System.out.println("No Employees Found");
		                    } else {

		                        for (ModelBankApplication emp : employees) {
		                            emp.display();
		                        }
		                    }

		                    break;

		                // SEARCH EMPLOYEE
		                case 3:

		                    System.out.print("Enter Employee ID to Search: ");
		                    int searchId = sc.nextInt();

		                    boolean found = false;

		                    for (ModelBankApplication emp : employees) {

		                        if (emp.id == searchId) {

		                            emp.display();
		                            found = true;
		                            break;
		                        }
		                    }

		                    if (!found) {
		                        System.out.println("Employee Not Found");
		                    }

		                    break;

		                // UPDATE EMPLOYEE
		                case 4:

		                    System.out.print("Enter Employee ID to Update: ");
		                    int updateId = sc.nextInt();

		                    boolean updated = false;

		                    for (ModelBankApplication emp : employees) {

		                        if (emp.id == updateId) {

		                            sc.nextLine();

		                            System.out.print("Enter New Name: ");
		                            emp.name = sc.nextLine();

		                            System.out.print("Enter New Salary: ");
		                            emp.salary = sc.nextDouble();

		                            System.out.println("Employee Updated Successfully");

		                            updated = true;
		                            break;
		                        }
		                    }

		                    if (!updated) {
		                        System.out.println("Employee Not Found");
		                    }

		                    break;

		                // DELETE EMPLOYEE
		                case 5:

		                    System.out.print("Enter Employee ID to Delete: ");
		                    int deleteId = sc.nextInt();

		                    boolean deleted = false;

		                    for (ModelBankApplication emp : employees) {

		                        if (emp.id == deleteId) {

		                            employees.remove(emp);

		                            System.out.println("Employee Deleted Successfully");

		                            deleted = true;
		                            break;
		                        }
		                    }

		                    if (!deleted) {
		                        System.out.println("Employee Not Found");
		                    }

		                    break;

		                // EXIT
		                case 6:

		                    System.out.println("Thank You");
		                    System.exit(0);

		                default:

		                    System.out.println("Invalid Choice");
		            }
		        }
		    }
		}