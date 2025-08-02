package bank.accounts;
public class Mainacc {
     public String name;
     public int age;
     public String gender;
     public String phno;
     public String acctype;
     public String accno;
     public String pan;
     public String aadhar;
     public double balance;
    public Mainacc(String holdername,String acctype,String gender,int age,String pan,String aadhar,double bal,String phno,String accno){
        this.name=holdername;
        this.age=age;
        this.gender=gender;
        this.acctype=acctype;
        this.phno=phno;
        this.accno=accno;
        this.balance=bal;
    }
    public Mainacc(String name,int age,String gender,double bal,String accno){
        this.name=name;
        this.age=age;
        this.accno=accno;
        this.accno=accno;
        this.balance=bal;
    }
    public Mainacc(String name,int age,String accno ,double bal){
        this.name=name;
        this.age=age;
        this.accno=accno;
        this.balance=bal;
    }
}
