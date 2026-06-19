package ATM;

import java.util.Scanner;
public class userinterface  {
	
	private static int status;
	
	

	public static void main(String[] args) {
		 Atmoperations impl=new  Atmoperations();
	  Scanner s=new Scanner(System.in);
	  int atmnumber=1234567;
	  int atmpin=1234;
	  System.out.println("Welcome To ATM Machine");
	  System.out. println("Enter the ATM Number");
	  int atmnum2=s.nextInt();
	  System.out .println("Enter the atm pin");
	  int atmpin2=s.nextInt();
	 
	int ch = 0;
	
	if(atmnumber==atmnum2 && atmpin==atmpin2) {
		  while(true) {
		  System.out.println(" 1.viewAvailbe\n 2.withdrawAmount\n 3.depostAmount\n 4.viewministatment\n 5.exit");
		  System.out.println("Enter the chose");
		  int ch1=s.nextInt();
		  if(ch1==1){
			  impl.viewBalance();
		  }
	  
	  
		  else if(ch1==2) {
			  System.out.println("Enter the amount to withdraw");
			  double withdrawamount=s.nextDouble();
			  impl.withdrawAmount(withdrawamount);}

	       else if(ch1==3){
		  System.out.println("Enter the amount to deposit ");
		  double depositamount=s.nextDouble();
		  impl.depositAmount(depositamount);
	
	  }
	       else if(ch1==4) {
	    	   impl.viewMinistatement();
	       }
	       else if(ch1==5) {
	    	   System.out.println("collect your atm card\n thank you");
	    	   System.exit(status);
	       }
	       
	   	}
	
	
	  }else {
		  System.out.println("Incorrect ATM Number or Pin");
	  }
	
	   
	}
	}
	  
	  
	  
	


