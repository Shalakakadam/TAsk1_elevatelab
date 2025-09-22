package com.Shalaka.Internship;

import java.util.*;

public class Task1_Calculator {
	
	public static double addition(double a,double b) {
		return a+b;
	}
	public static double subtraction(double a,double b) {
		return a-b;
	}
	public static double multiplication(double a,double b) {
		return a*b;
	}
	public static double division(double a,double b) {
		return a/b;
	}
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		boolean calci = true;
		
		while(calci) {
			System.out.println("Choose an operation");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");

			int choice = sc.nextInt();
			
			if(choice==5) {
				System.out.println("Exiting");
				break;
			}
			
			System.out.println("Enter your first num");
			double num1  = sc.nextDouble();
			System.out.println("Enter your second num");
			double num2 = sc.nextDouble();
			double result = 0;
			
		
		switch(choice) {
		case 1:result=addition(num1,num2);
		break;
		case 2:result=subtraction(num1,num2);
		break;
		case 3:result=multiplication(num1,num2);
		break;
		case 4:result=division(num1,num2);
		break;
		default:System.out.println("Invalid calculation");
		break;
		}
		
		System.out.println("result :" +result);
		
		System.out.println("Do you want to perform again??");
		String stringg = sc.next();
		if(!stringg.equalsIgnoreCase("yes")) {
			calci=false;
			System.out.println("Calculation closed");
		}
		
		}
		sc.close();
	}
	
	
	
}
