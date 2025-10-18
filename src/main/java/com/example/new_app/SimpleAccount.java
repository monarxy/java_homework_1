package com.example.new_app;
import java.util.logging.Logger;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class SimpleAccount implements Account{
	
	double cash;
	
	long bonuses;
	
	private static Logger log = Logger.getLogger(SimpleAccount.class.getName());
	
	Cashback cashback;
	
	boolean cashback_activated = false;
	
	public SimpleAccount(int cashback_type) {
		if (cashback_type == 0) {
			cashback = new MoneyCashback();
			cashback_activated = true;
		}
		if (cashback_type == 1) {
			cashback = new BonusCashback();
			cashback_activated = true;
		}
	}
	
	public double withdraw(double amount) {
		if (amount <= cash) {
			cash -= amount;
			cashback.accrue(amount);
			System.out.println("Деньги успешно сняты." + "\n");
			try {
				FileHandler fh = new FileHandler("/home/micha/eclipse-workspace/new_app/logs.log", true);
				log.addHandler(fh);
				fh.setFormatter(new SimpleFormatter());
				log.info("Пользователь снял " + amount + " рублей.");
			} catch (SecurityException | IOException e) {
				e.printStackTrace();
			}

			return amount;
		}
		else System.out.println("Введена некорректная сумма!");
		return 0;
	}
	
	public void deposit(double amount) {
		cash += amount;
		System.out.println("Деньги успешно внесены." + "\n");
	}
	
	public void info() {
		System.out.println("Обычный пользовательский счет. На балансе " + cash + " рублей" + "\n"
	    + "Бонусных баллов: " + bonuses + "\n");
	}
	
	public class MoneyCashback implements Cashback{
		public void accrue(double amount) {
			cash += amount * 0.1;
		}
	}
	
	public class BonusCashback implements Cashback{
		public void accrue(double amount) {
			bonuses += Math.round(amount * 0.5);
		}
	}
}
