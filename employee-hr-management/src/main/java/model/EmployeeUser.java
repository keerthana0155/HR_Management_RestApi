package model;

public class EmployeeUser {

	private int id;
	 private String name;
	 private String dept;
	 private String dessignation;
	 public EmployeeUser(int id, String name, String dept, String dessignation, double salary) {
		 super();
		 this.id = id;
		 this.name = name;
		 this.dept = dept;
		 this.dessignation = dessignation;
		 this.salary = salary;
	 }
	 private double salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getDessignation() {
		return dessignation;
	}
	public void setDessignation(String dessignation) {
		this.dessignation = dessignation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	 

	}


