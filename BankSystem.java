//SimpleBankSystem
package bank_system;

class Account{
	
	String holdname;
	long acnumber;
	Account(String holdname, long acnumber){
		
		this.holdname=holdname;
		this.acnumber=acnumber;
	}
	void showDetails() 
	{
		System.out.println("Account holder name:"+holdname);
		System.out.println("Account number:"+acnumber);
	}
	void calculateInterest() 
	{
		System.out.println("no intrest");
	}
	
}

class BankAccount extends Account
{
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	BankAccount(String holdname, int acnumber, double balance)
	{
		super(holdname,acnumber);
		this.balance=balance;
		
	}
	void deposit(double amount) 
	{
		System.out.println("Amount Deposit:"+amount);
		balance+=amount;
		System.out.println("After Deposit Updated balance is:"+balance);
		
	}
	void deposit(double amount,String mode) 
	{
		System.out.println("Amount Deposit:"+amount);
		System.out.println("Deposit amount using :"+amount+" "+mode+"mode");
		balance+=amount;
		System.out.println("After Deposit Updated balance is:"+balance);
	}
	void withdraw(double amount)
	{
		if(amount<=balance)
		{
			System.out.println("Amount withdraw:"+amount);
			balance-=amount;
			System.out.println("After withdraw Updated balance is:"+balance);
		}
			
	}
	void showBalance() 
	{
		System.out.println("Account balance:"+balance);
	}
	void calculateInterest() 
	{
		double intrest=balance*0.05;
		System.out.println("Intrest rate is:"+intrest);
		
	}
}

public class BankSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b=new BankAccount("Jayshree",201,2000);
		b.showDetails();
		b.deposit(500);
		b.deposit(1000,"Upi");
		System.out.println("------------------------------------");
		b.withdraw(500);
		b.showBalance();
		b.calculateInterest();

	}

}
