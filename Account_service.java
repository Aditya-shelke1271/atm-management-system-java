package com.java.project.jan4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Account_service  extends Account_info {
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void Create_account() {
		super.Create_account();
	}
	
	//Deposit amount
	@Override
	public void Deposit() {
		System.out.println("Enter the amount :- \t ");
		double Amt = sc.nextDouble();
		setBalance( getBalance() + Amt);
		
	}
	
	//WIthdrew Amount
	@Override
	public void withdraw()  {
		System.out.println("Enter the amount :- \t ");
		double Amt = sc.nextDouble();
		
		System.out.println("Enter the pin :- \t");
		int pin = sc.nextInt();
		
		if(super.getSet_pin() == pin) {
			
		if(getBalance()> Amt) {
			
		
		setBalance( getBalance() - Amt);
		}else {
			System.out.println("Insufficient Balance...!");
		}
		}else {
			try {
			throw new InvalidPinException("Invalid pin");
			} catch (Exception e) {
				System.out.println("Enter the numbers"+e);
			}
			
		}
		
	}
	
	@Override
	public void Check_balance() {
		
		System.out.println("Balance is :- \t"+getBalance());
		
		
	}
	
	
	
	
	
	//Select of features
	public void choice1() {

	int  choice ;
		
			
		do {
		System.out.println("\n\nOption :-");
		
		System.out.println("1. Check balance");
		System.out.println("2. Deposit");
		System.out.println("3. Withdraw");
		System.out.println("4. New pin");
		System.out.println("5. Exit \n");
		
		while(true) {
			try {
				System.out.println("choice is :- ");
				 choice = sc.nextInt();
				 break;
			}
			 catch(InputMismatchException a) {
				 System.out.println("Enter Integer only...!");
				 sc.next();
			 }
		}

		
		
		switch(choice) {
		
		case 1: 
			this.Check_balance();
			break;
			
		case 2:
			this.Deposit();
			break;
			
		case 3:
			this.withdraw();
			break;
			
		case 4:
			System.out.println("Enter Account number :- ");
			int ac_number = sc.nextInt();
			
			System.out.println("Enter old pin :-  ");
			int o_pin_number = sc.nextInt();
			
			if(getAccount_number() == ac_number && getSet_pin() == o_pin_number ) {
				
				System.out.println("Enter new pin :- \t ");
				int new_pin = sc.nextInt();
				super.setSet_pin(new_pin);
				System.out.println("New pin is :-"+new_pin);
				
			}else {
				
			}
			
			break;
			
		case 5:
			System.out.println("\n \t\t\t\tThanks for using app....! ");
			
		
		}
		}while(choice != 5);
		
		
	
	}
	
}
