package com.bank;


import java.util.ArrayList;
import java.util.Scanner;

//3. 创建一个Customer类，用于表示一个客户，包含姓名、身份证号等属性，以及关联的Account对象
public class Customer
{
    public static ArrayList<Customer> CUSTOMERS = new ArrayList<>();
    private String name;
    private String idNumber;
    private ArrayList<Account> accounts = new ArrayList<>();
    public Customer()
    {

    }
    public Customer(String name, String idNumber)
    {
        this.name = name;
        this.idNumber = idNumber;
    }
    //提供一个调用Bank中开户方法的创建新账号的方法
    public void createAccount()
        {
            System.out.println("请输入开户类型与密码");
            Scanner scanner = new Scanner(System.in);
            String accountType = scanner.next();
            int key = scanner.nextInt();
            Bank.openAccount(accountType, key, this.name, this.idNumber);
        }

        //提供一个调用Bank中销户等操作的方法
    public void closeAccount()
            {
                System.out.println("请输入销户的账号ID与密码");
                Scanner scanner = new Scanner(System.in);
                String accountId = scanner.next();
                int key = scanner.nextInt();
                Bank.closeAccount(accountId, key);
            }
            //提供一个查询客户所拥有的所有账户的方法
    public void checkAccounts(){
        System.out.println("客户：" + this.name + "所拥有的账户有：");
        for (int i = 0; i < this.accounts.size(); i++) {
            System.out.println(this.accounts.get(i).getAccountId()+this.accounts.get(i).getAccountType());
        }
    }


    public ArrayList<Account> getAccounts()
    {
        return accounts;
    }

    public void setAccounts(ArrayList<Account> accounts)
    {
        this.accounts = accounts;
    }

    public static ArrayList<Customer> getCUSTOMERS()
    {
        return CUSTOMERS;
    }

    public static void setCUSTOMERS(ArrayList<Customer> CUSTOMERS)
    {
        Customer.CUSTOMERS = CUSTOMERS;
    }

    public String getIdNumber()
    {
        return idNumber;
    }

    public void setIdNumber(String idNumber)
    {
        this.idNumber = idNumber;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }
}
