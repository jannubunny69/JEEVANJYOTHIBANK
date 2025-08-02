package bank;

public class Loans {
   public String loantype;
    public String applicantname;
   public  float amount;
    public String status;
    public Loans(String loantype,String applicantname,float amount,String status){
        this.loantype=loantype;
        this.applicantname=applicantname;
        this.amount=amount;
        this.status=status;
    }
    public Loans() {
        }
}
