package com.pluralsight1;
import com.pluralsight.finance.*;

public class FinanceApp {
    public static void main(String[] args) {
        // Test code from Exercise Part 2
        BankAccount account1 = new BankAccount(123, "Pam", 12500);
        Valuable account2 = new BankAccount(456, "Gary", 1500);
        account1.deposit(100);

        System.out.println("Account 1 (Pam) balance: $" + account1.getBalance());
        System.out.println("Account 1 value: $" + account1.getValue());

        System.out.println("\nAccount 2 (Gary) value: $" + account2.getValue());
    }
}
