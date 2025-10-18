package com.example.new_app;
import java.util.*;

public class BankServer {
	HashMap<Integer, Account> listOfUsersAccounts;
	
	public BankServer() {
		listOfUsersAccounts = new HashMap<Integer, Account>();
	}
	
	void openNewSimpleAccount(int cashback_type) {
		SimpleAccount new_account = new SimpleAccount(cashback_type);
		listOfUsersAccounts.put(listOfUsersAccounts.size(), new_account);
	}
	
	void openNewDeposite(double starting_sum) {
		Deposit new_account = new Deposit(starting_sum);
		listOfUsersAccounts.put(listOfUsersAccounts.size(), new_account);
	}
	
	void deposit(int id, double amount) {
		try {
			Account chosen_account = listOfUsersAccounts.get(id);
			chosen_account.deposit(amount);
		}
		catch(NullPointerException e){
			System.out.println("Нет такого счета!" + "\n");
		}
	}
	
	double withdraw(int id, double amount) {
		try {
			Account chosen_account = listOfUsersAccounts.get(id);
			return chosen_account.withdraw(amount);
		}
		catch(NullPointerException e){
			System.out.println("Нет такого счета!" + "\n");
		}
		return 0;
	}
	
	void showUsersAccountsInfo() {
		for (Map.Entry<Integer, Account> entry : listOfUsersAccounts.entrySet()) {
			System.out.println("Id счета: " + entry.getKey() + "\n" + "Информация о счете: ");
            entry.getValue().info();
		}
	}
}
