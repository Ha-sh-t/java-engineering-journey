package day_1;

import java.lang.*;
import java.util.*;

public class EmployeeSalaryCalculator
{
	public static void main(String[] args)
	{
		EmployeeObject employee = new EmployeeObject(100000,20000,5000);
		double totalPay = employee.calculateTotalSalary();
		double averagePay = employee.averageMonthlySalary();
		
		System.out.println("Employee total pay: "+ totalPay);
		System.out.println("Employee average pay: "+ averagePay);
	}
}

class EmployeeObject
{
	private int basicPay;
	private double HRA;
	private double bonus;

	
	EmployeeObject(int basicPay, double HRA, double bonus)
	{
		this.basicPay = basicPay;
		this.HRA = HRA;
		this.bonus = bonus;
	}
	
	public double calculateTotalSalary()
	{
		return HRA+basicPay+bonus;
	}
	
	public double averageMonthlySalary()
	{
		return (this.calculateTotalSalary()/12);
	}
}