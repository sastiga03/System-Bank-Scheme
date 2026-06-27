package com.wipro.bank.main;
import java.util.*;

import com.wipro.bank.service.BankService;
public class Main {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter tenure :");
	int tenure=sc.nextInt();
	System.out.println("Enter principlemount:");
	float principleamount=sc.nextFloat();
	System.out.println("Enter age :");
	int age=sc.nextInt();
	System.out.println("Enter gender :");
	String gender=sc.next();
	BankService bs= new BankService();
	bs.calculate(principleamount, tenure, age, gender);
	
	sc.close();
	}

}
