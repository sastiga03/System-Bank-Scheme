package com.wipro.bank.service;

import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;

public class BankService    {
	public boolean validateData(float principal,int tenure,int age,String gender) {
		try {
			if(principal >=500 && (tenure==5 || tenure==10) && (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) && (age >1 || age<100)) {
				return true;
			}
			else {
				throw new BankValidationException();
			}
		}
		catch(BankValidationException e) {
			e.printStackTrace();
		}
		return false;
		
	}
	public void calculate(float principal,int tenure,int age,String gender) {
		if(validateData( principal, tenure, age, gender)) {
			RDAccount rd=new RDAccount(tenure, principal);
			rd.setIntrest(age,gender);
			System.out.println(rd.rateOfInterest);
			System.out.println(rd.calculateInterest());
			System.out.println(rd.calculateAmountDeposited());
			System.out.println(rd.calculateMaturity(principal,age));
			
			
		}
	}
}

