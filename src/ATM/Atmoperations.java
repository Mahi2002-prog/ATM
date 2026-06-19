package ATM;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Atmoperations implements Atminterface {

    ATM atm = new ATM();
    Map<Double,String> Ministmt=new HashMap<>();
//	private String d;
	public void viewBalance() {
		System.out.println("AvailableBalance:"+atm.getBalance());
		
	}

	
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount %500==0) {
			if(withdrawAmount<=atm.getBalance()) {
				System.out.println("collect the chash"+withdrawAmount);
				atm.setBalance(atm.getBalance()-withdrawAmount);
				Ministmt.put(withdrawAmount," Amount withdraw");
				viewBalance();
				
			}
			else {
				System.out.println("infficient Balance");
			}
			
				
			
		}
		else {
			System.out.println("enter the amount in terms of 500");
		}
		
		
		
	}

	
	public void depositAmount(double depositAmount) {
		System.out.println("depositedAmount is:"+depositAmount);
		atm.setBalance(atm.getBalance()+depositAmount);
		Ministmt.put(depositAmount, "Deposited Successfully");
		viewBalance();
		
	}


	public void viewMinistatement() {
		Set<Double> set=Ministmt.keySet();
		for(Double d:set) {
		
		System.out.println(d+"="+Ministmt.get(d));
		}
		
		
	}

}
