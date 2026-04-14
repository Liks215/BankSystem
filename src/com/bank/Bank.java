package com.bank;

import java.util.Scanner;

public class Bank
{

    public static void openAccount(String accountType, int Key, String name, String idNumber)
    {
        Account account = new Account();
        account.setAccountType(accountType);
        account.setKey(Key);
        //随机生成一个ID且不与已经存在的ID相同
        String accountId = "";
        while (true)
        {
            accountId = String.valueOf((int)(Math.random() * 10000000));
            boolean isDuplicate = false;
            for (Account existingAccount : Account.ACCOUNTS)
            {
                if (existingAccount.getAccountId().equals(accountId))
                {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate)
            {
                account.setAccountId(accountId);
                break;
            }
        }
        System.out.println("开户成功，账户ID为：" + accountId + "，账户类型为：" + accountType);
        Account.ACCOUNTS.add(account);
        
        // 将账户添加到对应客户的账户列表中
        for (Customer customer : Customer.CUSTOMERS)
        {
            if (customer.getName().equals(name) && customer.getIdNumber().equals(idNumber))
            {
                customer.getAccounts().add(account);
                break;
            }
        }
    }

    //提供一个注销账户的方法
    public static void closeAccount(String accountId, int key)
    {
        for (int i = 0; i < Account.ACCOUNTS.size(); i++)
        {
            if (Account.ACCOUNTS.get(i).getAccountId().equals(accountId) && Account.ACCOUNTS.get(i).getKey() == key)
            {
                if (Account.ACCOUNTS.get(i).getBalance() == 0)
                {
                    Account removedAccount = Account.ACCOUNTS.remove(i);
                    
                    // 从对应客户的账户列表中移除该账户
                    for (Customer customer : Customer.CUSTOMERS)
                    {
                        customer.getAccounts().remove(removedAccount);
                    }
                    
                    System.out.println("销户成功，账户ID为：" + accountId);
                    return;
                } else
                {
                    System.out.println("销户失败，账户余额不为零！");
                    return;
                }
            }
        }
        System.out.println("销户失败，账户ID不存在或密码错误！");
    }

    //生成需要验证账号贺密码并调用Account中取款的一个取款的方法
    public static void withdraw(String accountId, int key, double amount)
    {
        for (int i = 0; i < Account.ACCOUNTS.size(); i++)
        {
            if (Account.ACCOUNTS.get(i).getAccountId().equals(accountId) && Account.ACCOUNTS.get(i).getKey() == key)
            {
                Account.ACCOUNTS.get(i).withdraw(amount);
                return;
            }
        }
        System.out.println("取款失败，账户ID不存在或密码错误！");
    }

    //生成需要验证账号并提醒用户账号是否正确的调用Account中存款的一个存款的方法
    public static void deposit(String accountId, double amount)
    {
        for (int i = 0; i < Account.ACCOUNTS.size(); i++)
        {
            if (Account.ACCOUNTS.get(i).getAccountId().equals(accountId))
            {
                System.out.println("您需要存款的账号是：" + accountId + " ? 请输入yes以确认");
                Scanner scanner = new Scanner(System.in);
                String input = scanner.nextLine();
                if (input.equals("yes"))
                {
                    Account.ACCOUNTS.get(i).deposit(amount);
                    return;
                } else
                {
                    System.out.println("存款失败，请重新输入！");
                    return;
                }
            }
        }
        System.out.println("存款失败，账户ID不存在！");
    }

    //提供一个调用Account中转账的转账方法
    public static void transfer(String accountId, int key, String targetAccountId, double amount)
    {
        for (int i = 0; i < Account.ACCOUNTS.size(); i++)
        {
            if (Account.ACCOUNTS.get(i).getAccountId().equals(accountId))
            {
                // 验证密码
                if (Account.ACCOUNTS.get(i).getKey() != key)
                {
                    System.out.println("转账失败，密码错误！");
                    return;
                }
                
                for (int j = 0; j < Account.ACCOUNTS.size(); j++)
                {
                    if (Account.ACCOUNTS.get(j).getAccountId().equals(targetAccountId))
                    {
                        System.out.println("您需要转账到的账号是：" + targetAccountId + " ?");
                        Scanner scanner = new Scanner(System.in);
                        String input = scanner.nextLine();
                        if (input.equals("是"))
                        {
                            Account.ACCOUNTS.get(i).transfer(Account.ACCOUNTS.get(j), amount);
                        } else
                        {
                            System.out.println("转账失败，请重新输入！");
                        }
                        return;
                    }
                }
                System.out.println("转账失败，目标账户ID不存在！");
                return;
            }
        }
        System.out.println("转账失败，转出账户ID不存在！");
    }

    //提供一个创建客户的方法
    public static void createCustomer(String name, String idNumber) {
        //提供一个判断客户是否存在的方法
        for (int i = 0; i < Customer.CUSTOMERS.size(); i++) {
            if (Customer.CUSTOMERS.get(i).getName().equals(name) && Customer.CUSTOMERS.get(i).getIdNumber().equals(idNumber)) {
                System.out.println("客户已存在！");
                return;
            }
        }
        //客户不存在，创建新客户
        Customer customer = new Customer(name, idNumber);
        Customer.CUSTOMERS.add(customer);
        System.out.println("客户创建成功！");
        System.out.println("当前客户总数：" + Customer.CUSTOMERS.size());
        System.out.println("客户姓名：" + customer.getName() + "，身份证号：" + customer.getIdNumber());
    }

    //提供一个登录客户的方法
    public static Customer loginCustomer(String name, String idNumber) {
        for (int i = 0; i < Customer.CUSTOMERS.size(); i++) {
            if (Customer.CUSTOMERS.get(i).getName().equals(name) && Customer.CUSTOMERS.get(i).getIdNumber().equals(idNumber)) {
                System.out.println("登录成功！");

                return Customer.CUSTOMERS.get(i);
            }
        }
        return null;
    }

    public static void checkBalance( String accountId, int key) {

        for (int i = 0; i < Account.ACCOUNTS.size(); i++) {
            if (Account.ACCOUNTS.get(i).getAccountId().equals(accountId) && Account.ACCOUNTS.get(i).getKey() == key) {
                System.out.println("当前余额为：" + Account.ACCOUNTS.get(i).getBalance());
                return;
            }
        }
        System.out.println("查询失败，账户ID不存在或密码错误！");
    }
}




    



