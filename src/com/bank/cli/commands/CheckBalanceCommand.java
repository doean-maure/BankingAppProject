package com.bank.cli.commands;

import java.util.List;

import com.bank.cli.views.ConsoleView;
import com.bank.cli.views.InputHandler;
import com.bank.models.BankAccount;
import com.bank.models.Customer;

public class CheckBalanceCommand implements Command {
    private final Customer customer;
    private final InputHandler input;
    private final ConsoleView view;

    public CheckBalanceCommand(Customer customer, InputHandler input, ConsoleView view) {
        this.customer = customer;
        this.input = input;
        this.view = view;
    }    
    
    public void execute() {
        BankAccount account = selectAccount(customer);
        if (account == null) return;
        view.displayMessage(account.getAccountType() + " BALANCE: P" + account.getBalance());
    }

    private BankAccount selectAccount(Customer customer) {
        view.displayMessage("\nSELECT ACCOUNT:");
        List<BankAccount> accounts = customer.getAccounts();
        for (int i = 0; i < accounts.size(); i++) {
            view.displayMessage((i+1) + ". " + accounts.get(i).getAccountType() + " (" + accounts.get(i).getAccountNumber() + ")");
        }
        System.out.println("------------------------------------------------------------");
        int choice = input.readInt("CHOICE");
        if (choice > 0 && choice <= accounts.size()) {
            return accounts.get(choice - 1);
        } 
        view.displayErrorMessage("INVALID ACCOUNT SELECTION");
        return null;
    }

    public String getDescription() {
        return "Check Balance";
    }
}
