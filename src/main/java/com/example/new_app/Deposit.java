package com.example.new_app;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class Deposit implements Account{
	double cash;
	
	int day_of_closing;
	int month_of_closing;
	int year_of_closing;
	LocalDate date_of_closing;
	
	public Deposit(double starting_sum) {
		cash = starting_sum;
		date_of_closing = LocalDate.now().plusMonths(1);
		ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
		long delay = ChronoUnit.DAYS.between(LocalDate.now(), date_of_closing);
		scheduler.schedule(eventTask, delay, TimeUnit.DAYS);
	}
	
    Runnable eventTask = () -> {
        cash *= 1.2;
    };
	
	public double withdraw(double amount) {
		assert amount <= cash : "Введена некорректная сумма!";
			if (LocalDate.now().isAfter(date_of_closing)) {
				cash -= amount;
				return amount;
			}
			else {
				System.out.println("Дата закрытия вклада еще не наступила. Ждите." + "\n");
			}
		return 0;
	}
	
	public void deposit(double amount) {
		if (LocalDate.now().isAfter(date_of_closing))
			cash += amount;
		else 
			System.out.println("Дата закрытия вклада еще не наступила. Ждите." + "\n");
	}
	
	public void info() {
		System.out.println("Вклад. На балансе " + cash + " рублей" + "\n"	);
	}
}
