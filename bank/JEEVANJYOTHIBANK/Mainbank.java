package bank.JEEVANJYOTHIBANK;
import java.util.*;
import bank.employ.Bankmain;
public class Mainbank {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean choice=true;
        System.out.println("hello ");
        Bankmain obj=new Bankmain();
        obj.initializeemployees();
        System.out.println("welcome to JEEVANJYOTHIBANK");
    // Scanner sc=new Scanner(System.in);
        while(choice){
            System.out.println("please select  your choice");
            System.out.println("1.create account");
            System.out.println("2.check account  balance");
            System.out.println("3.deposit money");
            System.out.println("4.withdraw money");
            System.out.println("5.loans");
            System.out.println("6.employee login");
            System.out.println("7.manager login");
            System.out.println("8.Exit");           
            int a=sc.nextInt();
            sc.nextLine();
            switch (a) {
                case 1:
                    System.out.print("enter details :\n 1.name \n 2.age \n 3.gender \n 4.balance\n");
                    String name=sc.nextLine();
                    if (!sc.hasNextInt()) { 
                        System.out.println("Invalid age input.");
                        sc.next();
                        continue;
                    }
                    int age=sc.nextInt();
                    sc.nextLine();
                    String gender=sc.nextLine();
                    double bal=sc.nextDouble();
                    sc.nextLine();
                    obj.createaccount(name, age,gender,bal);
                    System.out.println("account created successfully");
                    break;
                case 2:
                System.out.print("enter details :\n 1.name \n 2.acno \n ");
                String nam=sc.nextLine();
                String accnum=sc.nextLine();
                obj.checkbalance(nam,accnum);
                    break;
             
                case 3:
                System.out.print("enter details :\n 1.name \n 2.acno \n 3.amount to deposit\n");
                String nm=sc.nextLine();
                double amt=sc.nextDouble();
                sc.nextLine();
                obj.deposit(nm,amt);
                        break;
                case 4:
                System.out.print("enter details :\n 1.name \n 2.acno \n 3.amount to deposit\n");
                String name1=sc.nextLine();
                double amount1=sc.nextDouble();
                sc.nextLine();
                obj.withdraw(name1,amount1);
                    break;
            
                case 5:
                System.out.print("Welcome to the loans");
                System.out.println("enter your details");
                System.out.println("enter loantype,applicantname,amount");
                String loananme=sc.nextLine();
                String applicantname=sc.nextLine();
                float loanamount=sc.nextFloat();
                sc.nextLine();
                System.out.println("first create an account in bank");
                System.out.print("enter details :\n 1.name \n 2.age \n 3.gender \n 4.balance\n");
                    String Lname=sc.nextLine();
                    int Lage=sc.nextInt();
                    sc.nextLine();
                    String Lgender=sc.nextLine();
                    double Lbal=sc.nextDouble();
                    sc.nextLine();
                    obj.createaccount(Lname, Lage,Lgender,Lbal);
                obj.newloan(loananme, applicantname, loanamount, "registered");
                System.out.println("registeredd for loan successfully");
                    break;
                case 6:
                System.out.println("please enter your name");
                String name3=sc.nextLine();
                System.out.println("please enter your post");
                String post2=sc.nextLine();
                obj.employlogin(name3,post2);
                    break;
                case 7:
                System.out.println("please enter your name");
                String name2=sc.nextLine();
                System.out.println("please enter your post");
                String post1=sc.nextLine();
                obj.managerlogin(name2,post1);
                    break;
                case 8:
                choice=false;
                    break;
                default:
                    break;   
            }
        }
        sc.close();
    }

}
