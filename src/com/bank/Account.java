package com.bank;


import java.util.ArrayList;

public class Account {
    public static ArrayList<Account>ACCOUNTS = new ArrayList<>();
    //2. 创建一个Account类，用于表示一个银行账户，包含账户ID、账户类型、余额等属性，以及存款、取款、转账等方法。
    private String accountId;
    private String accountType;
    private int key;
    private double balance;




    //提供一个存款的方法
    public void deposit(double amount) {
        balance += amount;
        System.out.println("存款成功，当前余额为：" + balance);
    }

    //提供和一个取款的方法
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("取款失败，余额不足！");
        } else {
            balance -= amount;
            System.out.println("取款成功，当前余额为：" + balance);
        }
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    //提供一个转账的方法
    public void transfer(Account targetAccount, double amount) {
        if (amount > balance) {
            System.out.println("转账失败，余额不足！");
        } else {
            balance -= amount;
            targetAccount.balance += amount;
            System.out.println("转账成功，当前余额为：" + balance);
        }
    }


}