package com.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DbCon 
{
	public  static Connection getDbConnection() 
	{	Connection con =null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			 con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
			
			
		} catch (Exception e) {
		e.printStackTrace();
		}
		return con;
	}
}
