package com.krishna;

public class ModelBankApplication {
	

	    int id;
	    String name;
	    double salary;

	    ModelBankApplication(int id, String name, double salary) {
	        this.id = id;
	        this.name = name;
	        this.salary = salary;
	    }

	    void display() {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	        System.out.println("Salary: " + salary);
	        System.out.println("-------------------");
	    }
	}

