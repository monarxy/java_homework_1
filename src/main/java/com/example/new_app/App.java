package com.example.new_app;
import java.util.Scanner;


/**
 * Hello world!
 *
 */

public class App 
{
	BankServer server = new BankServer();
   
	void userInterface() {
    	Scanner scanner = new Scanner(System.in);

        System.out.print("Что вы хотите сделать? "+ "\n" + "1 -- Открыть новый счет" + "\n" +
        "2 -- Открыть вклад" + "\n" + "3 -- Снять деньги со счета\"" + "\n" 
        + "4 -- Пополнить счета" + "\n" + "5 -- Просмотреть информацию о счетах "+ "\n" 
        + "6 -- Выйти" + "\n" );
        int number = scanner.nextInt();
        
        if (number == 1) openNewSimpleAccountWrapper();
        if (number == 2) openNewDepositeWrapper();
        if (number == 3) withdrawWrapper();
        if (number == 4) depositWrapper();
        if (number == 5) showUsersAccountsInfoWrapper();
        if (number == 6) System.exit(0);
	}
	
    void openNewSimpleAccountWrapper() {
		 System.out.print("Создание нового счета...");
		 System.out.print("Выберите тип кешбека, подходящего вам: " + "\n" +
		 "0 -- Денежный кэшбек" + "\n" + "1 -- Кэшбек бонусами" + "\n" +
	     "2 -- Без кэшбека" + "\n");
		 Scanner scanner = new Scanner(System.in);
		 int number = scanner.nextInt();
		 server.openNewSimpleAccount(number);
		 System.out.print("Новый счет создан! Теперь вы можете его пополнить.");
	}
	
	void openNewDepositeWrapper() {
		System.out.print("Создание нового вклада...");
		System.out.print("Вклады только на месяц. Введите сумму, которую хотите положить" + "\n");
		Scanner scanner = new Scanner(System.in);
		int number = scanner.nextInt();
		server.openNewDeposite(number);
		System.out.print("Вклад успешно создан!");
	}
	
	void openNewSavingAccountWrapper() {
		System.out.print("Создание нового накопительного счета");
		System.out.print("Новый накопительный счет создан! Теперь вы можете его пополнить.");
	}
	
	void showUsersAccountsInfoWrapper() {
		server.showUsersAccountsInfo();
	}
	
	void depositWrapper() {
		System.out.print("Пополнение счета. Выберите счет: " + "\n");
		showUsersAccountsInfoWrapper();
		Scanner scanner = new Scanner(System.in);
		int id = scanner.nextInt();
		System.out.print("Пополнение счета. Введите сумму пополнения: " + "\n");
		double amount = scanner.nextDouble();
		server.deposit(id, amount);
	}
	
	void withdrawWrapper() {
		System.out.print("Снятие со счета. Выберите счет: " + "\n");
		showUsersAccountsInfoWrapper();
		Scanner scanner = new Scanner(System.in);
		int id = scanner.nextInt();
		System.out.print("Снятие со счета. Введите сумму снятия: " + "\n");
		double amount = scanner.nextDouble();
		server.withdraw(id, amount);
	}
	
    public static void main( String[] args )
    {
    	App s = new App();
    	while (true) {
    		s.userInterface();
    	}
    }
}
