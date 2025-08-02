package bank.employ;
public class Employee {
    String name;
    String post;
    int age;
    String gender;
    double salary;
    int attcount;
    public Employee(String name,int age,String gender,String post,double salary,int attcount){
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.post=post;
        this.salary=salary;
        this.attcount=attcount;
    }
}