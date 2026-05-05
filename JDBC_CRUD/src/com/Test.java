package com;

import java.util.Scanner;
import com.entity.Employee;
import com.operation.EmployeeOperation;

public class Test {
	public static void main(String[] args) {

		EmployeeOperation operation = new EmployeeOperation();
		Scanner sc = new Scanner(System.in);
		int choice = 0;

		while (choice != 6) {

			System.out.println("\n*** Employee Management System ***");
			System.out.println("1. Add Employee");
			System.out.println("2. Get Employee By ID");
			System.out.println("3. Get All Employees");
			System.out.println("4. Update Employee");
			System.out.println("5. Delete Employee");
			System.out.println("6. Exit");
			System.out.println("Enter your choice:");

			choice = sc.nextInt();

			switch (choice) {

			case 1:
				Employee emp = new Employee();

				System.out.println("Enter name:");
				emp.setName(sc.next());

				System.out.println("Enter salary:");
				emp.setSalary(sc.nextDouble());

				System.out.println("Enter Department:");
				emp.setDepartment(sc.next());

				System.out.println("Enter age:");
				emp.setAge(sc.nextInt());

				String msg = operation.addEmployee(emp);
				System.out.println(msg);
				break;

			case 2:
				System.out.println("Enter id:");
				int id = sc.nextInt();

				Employee employeeById = operation.getEmployeeById(id); // FIXED
				System.out.println(employeeById);
				break;

			case 3:
				System.out.println(operation.getAllEmployees());
				break;

			case 4:
				Employee e = new Employee();

				System.out.println("Enter ID:");
				e.setId(sc.nextInt());

				System.out.println("Enter name:");
				e.setName(sc.next());

				System.out.println("Enter salary:");
				e.setSalary(sc.nextDouble());

				System.out.println("Enter department:");
				e.setDepartment(sc.next());

				System.out.println("Enter age:");
				e.setAge(sc.nextInt());

				System.out.println(operation.updateEmployee(e));
				break;

			case 5:
				System.out.println("Enter ID:");
				int deleteId = sc.nextInt();
				System.out.println(operation.deleteEmployeeById(deleteId));
				break;

			case 6:
				System.out.println("Thank you!");
				break;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}
}