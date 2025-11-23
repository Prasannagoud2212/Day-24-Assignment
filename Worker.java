package com.codegnan.inheritance;

import java.util.Scanner;

public class Worker {
	    Worker(int id, int salary) {
	        System.out.println("ID: " + id + ", Salary: " + salary);
	    }
	}

	class employee extends Worker {
	    employee(int id, int salary) {
	        super(id, salary); // calling superclass constructor
	    }
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int id = sc.nextInt();
	        int salary = sc.nextInt();
	        employee emp = new employee(id, salary); // triggers Worker constructor
	    sc.close();
	    }
	}



