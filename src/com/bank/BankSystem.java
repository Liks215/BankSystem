package com.bank;

import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
         while( true) {
             System.out.println("欢迎来到银行系统！");
             System.out.println("请选择操作：1.登录客户账号 2.注册客户账号 3.取钱 4.转钱 5.存钱 6.查询余额");
             Scanner scanner = new Scanner(System.in);
             int choice = scanner.nextInt();
             switch (choice) {
                 case 1:
                     System.out.println("请输入用户名：");
                     String name = scanner.next();
                     System.out.println("请输入身份证号：");
                     String idNumber = scanner.next();
                     Customer customer = Bank.loginCustomer(name, idNumber);
                     if (customer == null) {
                         System.out.println("登录失败！");
                         break;
                     }
                     System.out.println("请选择操作：1.创建账号 2.销户 3.查看拥有账户");
                     switch(scanner.nextInt()){
                         case 1:
                             customer.createAccount();
                             break;
                         case 2:
                             customer.closeAccount();
                             break;
                         case 3:
                             customer.checkAccounts();
                             break;
                         default:
                             System.out.println("输入错误！请重新输入！");
                             break;
                     }
                     break;
                 case 2:
                     System.out.println("请输入用户名：");
                     name = scanner.next();
                     System.out.println("请输入身份证号：");
                     idNumber = scanner.next();
                     Bank.createCustomer(name, idNumber);
                     break;
                 case 3:
                     System.out.println("请输入账号id：");
                     String accountId = scanner.next();
                     System.out.println("请输入密码：");
                     int key = scanner.nextInt();
                     System.out.println("请输入取钱金额：");
                     double amount = scanner.nextDouble();
                     Bank.withdraw(accountId, key, amount);
                     break;
                 case 4:
                     System.out.println("请输入转出账号id：");
                     accountId = scanner.next();
                     System.out.println("请输入密码：");
                     key = scanner.nextInt();
                     System.out.println("请输入转入账号id：");
                     String targetAccountId = scanner.next();
                     System.out.println("请输入转钱金额：");
                     amount = scanner.nextDouble();
                     Bank.transfer(accountId, key, targetAccountId, amount);
                     break;

                 case 5:
                     System.out.println("请输入账号id：");
                     accountId = scanner.next();
                     System.out.println("请输入密码：");
                     key = scanner.nextInt();
                     System.out.println("请输入存钱金额：");
                     amount = scanner.nextDouble();
                     Bank.deposit(accountId, amount);
                     break;

                 case 6:
                     System.out.println("请输入账号id：");
                     accountId = scanner.next();
                     System.out.println("请输入密码：");
                     key = scanner.nextInt();
                     Bank.checkBalance( accountId, key);
                     break;

                 default:
                     System.out.println("输入错误！请重新输入！");
                     break;
             }


             }
         }

    }

