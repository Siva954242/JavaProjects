package javaprojects;

import java.util.Scanner;

public class mdle {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter a string");
		String str=input.nextLine();
	    
		int len=str.length();
				int c=len/2;
		char ch[]=str.toCharArray();
		System.out.println	("middle character is: "+ch[c]);
				
		

	}

}
