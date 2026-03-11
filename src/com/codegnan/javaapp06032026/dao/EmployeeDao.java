package com.codegnan.javaapp06032026.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.codegnan.javaapp06032026.entity.Employee;

public class EmployeeDao {
	public void insertEmployee(Employee employee) {
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "INSERT INTO employee_information VALUES(";
		sql += employee.getEmployeeId();
		sql += ", '" + employee.getFirstName() + "'";
		sql += ", '" + employee.getLastName() + "'";
		sql += ", '" + employee.getDateOfJoining() + "'";
		sql += ", '" + employee.getEmailAddress() + "'";
		sql += ", '" + employee.getMobileNumber() + "')";
			
		int noOfRowsAffected = DatabaseUtility.executeDml(statement, sql);
		if(noOfRowsAffected != 0) {
			System.out.println("Record Successfully Saved.");
		}
		
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
	}
	
	public void selectAllEmployees() {
		DatabaseUtility.loadDriverClass();
		Connection connection = DatabaseUtility.createConnection();
		Statement statement = DatabaseUtility.createStatement(connection);
		
		String sql = "SELECT * FROM employee_information";
			
		ResultSet resultSet = DatabaseUtility.createResultSet(statement, sql);
		try {
			while(resultSet.next()) {
				Employee employee = new Employee();
				employee.setEmployeeId(resultSet.getInt("employee_id"));
				employee.setFirstName(resultSet.getString("first_name"));
				employee.setLastName(resultSet.getString("last_name"));
				employee.setDateOfJoining(resultSet.getString("date_of_joining"));
				employee.setEmailAddress(resultSet.getString("email_address"));
				employee.setMobileNumber(resultSet.getString("mobile_number"));
				
				System.out.println(employee);
				System.out.println();
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		DatabaseUtility.closeStatement(statement);
		DatabaseUtility.closeConnection(connection);
	}
}