package com.javaintro;

public class Employee {
	int employeeId;
	String employeeName;
	static int orgId = 1152;
	static String orgName = "Vishnu Institute of Technology Bhaimavaram";

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Hi welcome to instance and static varibles");
		Employee emp = new Employee();
		System.out.println("Accessing  static varibles directly");
		System.out.println(orgId);
		System.out.println(orgName);
		int a;
		//System.out.println("values of a :"+a); The local variable a may not have been initialized

		System.out.println("Accessing static varibles using class name");
		System.out.println("Organization id :" + Employee.orgId);
		System.out.println("Organization name :" + Employee.orgName);
		//The static field Employee.orgId should be accessed in a static way
		System.out.println("Accessing static varibles using object reference");
		System.out.println("Organization Id :" + emp.orgId);
		System.out.println("Organization Name :" + emp.orgName);

	}

}
