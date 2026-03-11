package com.codegnan.javaapp06032026.program;

import com.codegnan.javaapp06032026.dao.EmployeeDao;


public class MainProgram2 {
	public static void main(String[] args) {
		EmployeeDao employeeDao = new EmployeeDao();
		
		employeeDao.selectAllEmployees();		
	}
} 