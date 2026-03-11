package com.codegnan.javaapp06032026.program;

import java.util.Scanner;

import com.codegnan.javaapp06032026.dao.EmployeeDao;
import com.codegnan.javaapp06032026.entity.Employee;

public class MainProgram1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Employee ID: ");
		int input1 = scanner.nextInt();
		System.out.print("Enter First Name: ");
		String input2 = scanner.next();
		System.out.print("Enter Last Name: ");
		String input3 = scanner.next();
		System.out.print("Enter Date of Joining: ");
		String input4 = scanner.next();
		System.out.print("Enter Email Address: ");
		String input5 = scanner.next();
		System.out.print("Enter Mobile Number: ");
		String input6 = scanner.next();
		
		Employee employee = new Employee(input1, input2, input3, input4, input5, input6);
		
		EmployeeDao employeeDao = new EmployeeDao();
		employeeDao.insertEmployee(employee);
		
		scanner.close();
	}
} 
