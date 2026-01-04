package com.java.project.jan4;

import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class Account_info implements Bank {
	
	Scanner sc = new Scanner(System.in);
	
	private String Account_holder;
	private int Account_number;
	private int set_pin;
	private double Balance;
	
	
	
	
	
	public String getAccount_holder() {
		return Account_holder;
	}

	public void setAccount_holder(String account_holder) {
		Account_holder = account_holder;
	}

	public int getAccount_number() {
		return Account_number;
	}

	public void setAccount_number(int account_number) {
		Account_number = account_number;
	}

	public int getSet_pin() {
		return set_pin;
	}

	public void setSet_pin(int set_pin) {
		this.set_pin = set_pin;
	}

	public double getBalance() {
		return Balance;
	}

	public void setBalance(double balance) {
		Balance = balance;
	}
    
	
	// fill Account details
	@Override
	public void Create_account() {
		
		System.out.println("\t\t\t Create Account fill the details \n");
		
		
		System.out.println("Enter the name :- \t");
		 Account_holder = sc.next();
		
		
		while(true) {
			try {
		System.out.println("Enter Account number :- \t");
		Account_number = sc.nextInt();
		break;
	
		
		} catch(InputMismatchException f) {
			System.out.println("Invalid input..!");
			sc.nextLine();
			
		}
		}
		
		while(true) {
			try {
		System.out.println("Set pin :- \t");
		set_pin = sc.nextInt();
		break;
		
		} catch(InputMismatchException e) {
			System.out.println("Invalid input..!");
			sc.nextLine();
		}
		}
		
		System.out.println("\n\t\t\t Account created sucessful...!");
		System.out.println("-----------------------------------------------------------------------------------------------------------");
		
	}
	
	
}
