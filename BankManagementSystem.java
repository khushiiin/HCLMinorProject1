package Minor1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Design a console-based Bank Management System in Java that allows a user to 
//create a bank account and perform basic banking operations such as
//deposit, 
//withdrawal, 
//balance enquiry, 
//and account details display. 
//The data should be stored in file. 

//Use the concept of class,
//object,
//constructor,
//hierarchical inheritance, 
//encapsulation (access specifiers), 
//polymorphism (method overloading, method overriding, run time polymorphism) 
//and abstraction (abstract class, abstract method).


abstract class BankAccount{
	private int accNo;
	private String name;
	protected double balance;
	
	BankAccount(int accNo, String name, double balance){
		this.accNo= accNo;
		this.name = name;
		this.balance = balance;
		}
	
	public int getaccNo() {
		return accNo;
	}
	
	public String getname() {
		return name;
	}
	
	public double getBalance() {
		return balance;
	}
	
	
	abstract public void deposit(double amt);
	abstract public void withdrawal(double amt);
	
	public void display() {
		System.out.println("Account Number : " + accNo);
		System.out.println("Account Holder : " + name);
		System.out.println("Account Balance : " + balance);
		
	}
	
}

class SavingsAccount extends BankAccount{
	
	SavingsAccount(int accNo, String name, double balance) {
		super(accNo, name, balance);
	}
	
	public void deposit(double amt) {
		balance += amt;
		System.out.println("Amount deposited successfully.");
	}
	
	public void withdrawal(double amt) {
		if(balance - amt >= 500) {
			balance -= amt;
			System.out.println("Amount withdrawal successfully.");
		}else {
			System.out.println("Minimum balance Rs.500 required..");
		}
	}

}

class CurrentAccount extends BankAccount{
	
	CurrentAccount(int accNo, String name, double balance) {
		super(accNo, name, balance);
	}
	
	public void deposit(double amt) {
		balance += amt;
		System.out.println("Amount deposit successfully.");
	}
	
	public void withdrawal(double amt) {
		if(balance >= amt ) {
			balance -= amt;
			System.out.println("Amount withdrawal successfully.");
		}else {
			System.out.println("Insufficient Balance..");
		}
	}

}


class Bank {
	
	private List<BankAccount> accounts = new ArrayList<>();
	
	public void addAccount(BankAccount acc) {
		accounts.add(acc);
	}
	
	public BankAccount findAcc(int accNo) {
		for(BankAccount acc  : accounts) {
			if(acc.getaccNo() == accNo) return acc;
		}
		
		return null;
	}
}

public class BankManagementSystem{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bank bank = new Bank();
		
		while(true) {
			System.out.println("1. Create Account ");
			System.out.println("2. Deposit ");
			System.out.println("3. Withdrawal ");
			System.out.println("4. Balance Enquiry ");
			System.out.println("5. Display Account ");
			System.out.println("6. Exit");
			
			System.out.println("Enter your choice : ");
			int choice = sc.nextInt();
			
			
			switch(choice) {
			
			case 1 : 
				System.out.println("Account Number : ");
				int accNo = sc.nextInt();
				sc.nextLine();
				System.out.println("Account Holder : ");
				String name = sc.nextLine();
				System.out.println("Account Balance : ");
			    double balance = sc.nextDouble();
			    System.out.println("1. Savings ");
			    System.out.println("2. Current ");
				int type = sc.nextInt();
				
				BankAccount acc ;
				if(type == 1) {
					acc = new SavingsAccount(accNo , name , balance);
				}else {
					acc = new CurrentAccount(accNo, name , balance);
				}
				
				
				bank.addAccount(acc);
				System.out.println("Account Created Successfully..");
				break;
				
			case 2 : 
				System.out.println("Account Number : ");
				 accNo = sc.nextInt();
				 acc = bank.findAcc(accNo);
				 
				 if(acc != null) {
					 System.out.println("Amount : ");
						double amt = sc.nextDouble();
						acc.deposit(amt);
						 System.out.println("Amount deposited successfully.");
						 System.out.println("Updated Balance: "+ acc.getBalance());
				 }else {
					 System.out.println("Account not found.. ");
				 }
				 
				
				 break;
				 
			case 3 : 
				System.out.println("Account Number : ");
				 accNo = sc.nextInt();
				 acc = bank.findAcc(accNo);
				 
				 if(acc != null) {
					 System.out.println("Amount : ");
						double amt = sc.nextDouble();
						acc.withdrawal(amt);
				 }else {
					 System.out.println("Account not found.. ");
				 }
				 
				 
				 break;
				
			case 4 : 
				System.out.println("Account Number : ");
				 accNo = sc.nextInt();
				 acc = bank.findAcc(accNo);
				 
				 if(acc != null) {
						System.out.println("Balance : " + acc.getBalance());
				 }else {
					 System.out.println("Account not found.. ");
				 }
				 break;
				 
			case 5 : 
				System.out.println("Account Number : ");
				 accNo = sc.nextInt();
				 acc = bank.findAcc(accNo);
				 
				 if(acc != null) {
					acc.display();
				 }else {
					 System.out.println("Account not found.. ");
				 }
				 break;
				 
			case 6 : 
					 System.out.println("Exited...");
				     return;
				 
			default : 
					 System.out.println("Invalid Choice..");
			}
			
		}
	}
}