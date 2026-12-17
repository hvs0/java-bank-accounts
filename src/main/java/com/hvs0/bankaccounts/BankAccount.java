package com.hvs0.bankaccounts;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bank account that keeps a running balance and a history of transactions.
 *
 * <p>Amounts use {@link BigDecimal} so money is never rounded by floating-point
 * arithmetic. A withdrawal that would overdraw the account is rejected.
 */
public class BankAccount {

    /** The kind of change recorded in the history. */
    public enum Type { DEPOSIT, WITHDRAWAL }

    /** One line of account history. */
    public record Transaction(Type type, BigDecimal amount, BigDecimal balanceAfter) { }

    private final String accountNumber;
    private final String holderName;
    private BigDecimal balance = BigDecimal.ZERO;
    private final List<Transaction> history = new ArrayList<>();

    /**
     * Creates an account with a zero balance.
     *
     * @param accountNumber the unique number printed on statements
     * @param holderName    the name of the account holder
     */
    public BankAccount(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
    }

    /**
     * Adds money to the account.
     *
     * @param amount a positive amount
     * @throws IllegalArgumentException if the amount is not positive
     */
    public void deposit(BigDecimal amount) {
        requirePositive(amount);
        balance = balance.add(amount);
        history.add(new Transaction(Type.DEPOSIT, amount, balance));
    }

    /**
     * Removes money from the account.
     *
     * @param amount a positive amount no larger than the current balance
     * @throws IllegalArgumentException if the amount is not positive or exceeds the balance
     */
    public void withdraw(BigDecimal amount) {
        requirePositive(amount);
        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Insufficient funds: balance is " + balance);
        }
        balance = balance.subtract(amount);
        history.add(new Transaction(Type.WITHDRAWAL, amount, balance));
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    /** Returns an unmodifiable view of the transactions, oldest first. */
    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private static void requirePositive(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}
