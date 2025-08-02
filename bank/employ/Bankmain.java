package bank.employ;
import bank.Loans;
// import bank.employ.*;
import bank.accounts.Mainacc;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Iterator;
public class Bankmain{
    public Bankmain(){
    }
    HashMap<String,String>map=new HashMap<>(); // for acchondef name,acc number
    ArrayList<Employee>emplist=new ArrayList<>();
    ArrayList<Mainacc>accountantlist=new ArrayList<>();
    // Loans obj1=new Loans();
    ArrayList<Mainacc>activeaccounts=new ArrayList<>();
    ArrayList<Loans>loanlist=new ArrayList<>();
    ArrayList<Loans>activeloans=new ArrayList<>();
    Scanner scan=new Scanner(System.in);
    public void initializeemployees(){
        emplist.add(new Employee("sai prakash",24,"male","manager",75000.00,10));
        emplist.add(new Employee("nandini",23,"female","assaitant-manager",63000.00,10));
        emplist.add(new Employee("harshith",27,"male","cashier",45000.00,10));
        emplist.add(new Employee("pranith",29,"male","accountant",35000.00,10));
        emplist.add(new Employee("sidhartha reddy",26,"male","peon",22000.00,10));
        emplist.add(new Employee("rakesh",35,"male","peon-assistant",15000.00,5));
    }
    public void add(Employee emp){
        emplist.add(emp);
    }
    public static String generateacno(){
        StringBuffer str=new StringBuffer();
        Random random=new Random();
        int len=12;
        String digits="0123456789";
        for(int i=0;i<len;i++){
            int a=random.nextInt(10);
            str.append(digits.charAt(a));
        }
        return str.toString();
    }
    // public void createaccount(String holdername,String acctype,String gender,int age,String pan,String aadhar,double bal,String phno,String accno){
        public void createaccount(String holdername,int age,String gender,double bal){
            String acno=generateacno();
            map.put(holdername,acno);
        accountantlist.add(new Mainacc(holdername, age, gender,bal,acno));
    }
    public void add(Mainacc main){
        accountantlist.add(main);
    }
    public void deposit(String nm, double amt) {
        if(map.containsKey(nm)){
            // String acno=map.get(nm);
            for(Mainacc ac:accountantlist){
                if(ac.name.equalsIgnoreCase(nm)){
                    ac.balance=ac.balance+amt;
                    System.out.println("money deposit successful");
                }
            }
        }
        else{
            System.out.println("account details not found");
        }
    
    }
    public void checkbalance(String nam, String accnum) {
        if(map.containsKey(nam)){
            // String acno=map.get(nm);
            for(Mainacc ac:accountantlist){
                if(ac.name.equalsIgnoreCase(nam)){
                    System.out.println(ac.balance);
                    System.out.println("Balance Checking successful");
                }
            }
        }
        else{
            System.out.println("account details not found");
        }   
    }
    public void withdraw(String name1, double amount1) {
        if(amount1<100){
            System.out.println("please enter a valid amount greater than 100");
            return ;
        }
        if(map.containsKey(name1)){
            // String acno=map.get(nm);
            for(Mainacc ac:accountantlist){
                if(ac.name.equalsIgnoreCase(name1)){
                    if(ac.balance<amount1){
                        System.out.println("insufficient funds");
                        return;
                    }
                    ac.balance=ac.balance-amount1;
                    System.out.println("money withdraw successful");
                }
            }
        }
        else{
            System.out.println("account details not found");
        }

    }
    public void managerlogin(String name2,String post1) {
       if(name2!=null&&post1!=null){
        for(Employee emp:emplist){
        if(emp.name.equalsIgnoreCase(name2)&&emp.post.equals(post1)){
            manageroperatons();
        }
       }
    }
       else{
        System.out.println("manager not found");
       }
       
    }
    public void manageroperatons(){
            boolean run=true;
            while(run){
            System.out.println("1.View All Employees");
            System.out.println("2.Add Employ");
            System.out.println("3.Remove Employee");
            System.out.println("4.update Employee");
            System.out.println("5.view employ details");
            System.out.println("6.view Active loans");
            System.out.println("7.view loan request");
            System.out.println("8.view All Accounts");
            System.out.println("9.view Account");
            System.out.println("10.logout");
            int choice = scan.nextInt();
            scan.nextLine();
            switch(choice){
                case 1:
                for(Employee emp:emplist){
                    System.out.println("Employ Name: "+emp.name+"\n Employ Age "+emp.age+"\n Employ gender "+emp.gender+"\n Employ Salary :"+ emp.salary+"\n Working days :"+emp.attcount);
                }
                break;
                case 2:
                System.out.println("please enter the employ details\n1.Name\n 2.age \n3.Gender\n 4.Salary\n ");
                String Ename=scan.nextLine();
                int Eage=scan.nextInt();
                scan.nextLine();
                String Egender=scan.nextLine();
                double Esal=scan.nextDouble();
                scan.nextLine();
                String Epost=scan.nextLine();
                emplist.add((new Employee(Ename, Eage, Egender, Epost, Esal, 0)));
                System.out.println("Employ created");
                break;
                case 3:
                System.out.println("Enter employee name to remove:");
                String empname = scan.nextLine();
                boolean found = false;
                Iterator<Employee> iterator = emplist.iterator();
                while (iterator.hasNext()) {
                    Employee emp = iterator.next();
                    if (emp.name.equalsIgnoreCase(empname)) {
                        iterator.remove(); 
                        found = true;
                        break;
                    }
                }
                if(!found){
                    System.out.println("Employ not found");
                }
                break;
                case 4:
                System.out.println("not available yet");
                break;
                case 5:
                String empnam=scan.nextLine();
                boolean found1=false;
                for(Employee emp:emplist){
                    if(emp.name.equalsIgnoreCase(empnam)){
                        found1=true;
                    System.out.println("Employ Name: "+emp.name+"\n Employ Age "+emp.age+"\n Employ gender "+emp.gender+"\n Employ Salary :"+ emp.salary+"\n Working days :"+emp.attcount);
                    break;
                }}
                if(!found1){
                    System.out.println("Employ not found");
                }
                break;
                case 6:
                for(Loans active:activeloans){
                    System.out.println("applicantname "+active.applicantname+" loan due :"+active.amount);
                }
                break;
                case 7:
                for(Loans now:loanlist){
                    if(now.status.equalsIgnoreCase("approved")){
                        now.status="sanctioned";
                        activeloans.add(now);
                        for(Mainacc acc:accountantlist){
                            if(acc.name.equals(now.applicantname)){
                                acc.balance=acc.balance+now.amount;
                            }
                            System.out.println("loan amount sanctioned");
                        }
                    }
                }
                break;
                case 8:
                for(Mainacc acc:accountantlist){
                    System.out.println("account holder name: "+acc.name+"\n account number : "+ acc.accno);
                }
                break;
                case 9:
                System.out.println("Enter name of accountant");
                String searchname=scan.nextLine();
                for(Mainacc acc:accountantlist){
                    if(acc.name.equalsIgnoreCase(searchname)){
                    System.out.println("account holder name: "+acc.name+"\n account number : "+ acc.accno+" \n Gender: "+acc.gender);
                }}
                break;
                case 10:
                System.out.println("logged out");
                return;
                default:
                System.out.println("please enter a valid choice");
            }
            }
            
    }
    public void newloan(String loantype, String applicantname, float loanamount, String status) {
        loanlist.add(new Loans(loantype,applicantname,loanamount,status));
    }
    public void add(Loans newregisteredloan){
        loanlist.add(newregisteredloan);
    }
    public void employlogin(String name3, String post2) {
        if(name3!=null&&post2!=null){
            for(Employee emp:emplist){
            if(emp.name.equalsIgnoreCase(name3)&&emp.post.equalsIgnoreCase(post2)){
                employoperatons();
                            }
                           }
                    }
                    else{
                        System.out.println("employ not found");
                    }
                }
                    private void employoperatons() {
                        boolean run=true;
                        while(run){
                        System.out.println("1.attendence");
                        System.out.println("2.approve loan");
                        System.out.println("3.logout");
                        int choice=scan.nextInt();
                        scan.nextLine();
                        switch(choice){
                case 1:
                System.out.println("attendence is automatic");
                String name4=scan.nextLine();
                for(Employee emp:emplist){
                    if(emp.name.equalsIgnoreCase(name4)){
                        emp.attcount=emp.attcount+1;
                        }
                    }
                            
                break;
                case 2:
                    for(Loans now:loanlist){
                        if(now.status.equalsIgnoreCase("registered")){
                            now.status="approved";
                            System.out.println("loan is approved pending at manager to sanction");
                        
                        }
                    }
                    break;
                case 3:
                run=false;
                System.out.println("loggedout");
                break;
                default:
                System.out.println("please enter a valid choice");
                }
            }
                        
                    }
                    
                    
}