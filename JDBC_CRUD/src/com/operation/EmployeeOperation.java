package com.operation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.config.DbCon;
import com.entity.Employee;

// insert
public class EmployeeOperation
{	String msg=null;
	public String addEmployee(Employee employee) {
		
	Connection con= DbCon.getDbConnection();
	String sql="INSERT INTO employee (name, salary,department,age) VALUES(?,?,?,?)";
	
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1,employee.getName());
		ps.setDouble(2 , employee.getSalary());
		ps.setString(3,employee.getDepartment());
		ps.setInt(4, employee.getAge());
		
		int row = ps.executeUpdate();
		if(row>0)
		{
			msg="added recorde successfully";
		}
		else
		{
			msg="error ... try again";
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	
	
	
		
		return msg;
	}
// retrive records	
	public Employee getEmployeeById(int id)
	{
		Employee employee=null;
		try {
			Connection con= DbCon.getDbConnection();
			String sql ="SELECT * FROM employee WHERE id =?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				int eid = rs.getInt("id");
				String name = rs.getString("name");
				double salary = rs.getDouble("salary");
				String department = rs.getString("department");
				int age = rs.getInt("age");
				
				employee = new Employee(eid,name,salary,department,age);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}
	
	// 3. Get All
		public List<Employee> getAllEmployees() {
			List<Employee> list = new ArrayList<>();

			try {
				String query = "select * from employee";
				Connection con = null;
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery();

				while (rs.next()) {
					Employee emp = new Employee();
					emp.setId(rs.getInt("id"));
					emp.setName(rs.getString("name"));
					emp.setSalary(rs.getDouble("salary"));
					emp.setDepartment(rs.getString("department"));
					emp.setAge(rs.getInt("age"));
					list.add(emp);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			return list;
		}



// update
	public boolean updateEmployee(Employee emp) {
	    boolean Updated = false;

	    try {
	        Connection con = DbCon.getDbConnection();

	        String sql = "UPDATE employee SET name=?, salary=?, department=?, age=? WHERE id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, emp.getName());
	        ps.setDouble(2, emp.getSalary());
	        ps.setString(3, emp.getDepartment());
	        ps.setInt(4, emp.getAge());
	        ps.setInt(5, emp.getId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            Updated = true;
	        }
	        else
	        {
	        	Updated = false;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return Updated;
	}
	
// Delete
	public int deleteEmployeeById(int id) {
	    int statusCode = 0;
	    
	    try {
	        Connection con = DbCon.getDbConnection();

	        String sql = "DELETE FROM employee WHERE id=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, id);
	        int rows = ps.executeUpdate();

	        if (rows > 0) 
	        {
	        	statusCode = 200;//ok
	        }
	        else
	        {
	        	statusCode=402;// not found
	        }
	      
	    } catch (Exception e)
	    {
	      //  e.printStackTrace();
	    	statusCode=500;// something went wrong
	    }

	    return statusCode;
	}
}
