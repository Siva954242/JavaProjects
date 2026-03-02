package javaprojects;

public class loopingstatements {
	public static void main(String[] args) {
		//loops:set of statements repeated again and again
		//for loop
		//syntax:for(initialization; condition; increment/decrement){logic of loop}
		for (int i=1;i<=5;i++) {
			System.out.println("sachin");
		}
		
		//while loop
		//syntax:initialization,---while(condition){logic of loop}
		int j=1;
		while(j<=5) {
			System.out.println("rahul");
			j++;
		}
		
		//do---while
		//syntax:initialisation do{logic of loop and increment/decrement} while(condition);
		//even if the condition fails, the loop will be executed atleast once
		int k=1;
		do {
			System.out.println("dhoni");
			k++;
		}while(k<=5);
		
		//failure condition
		//even if the condition fails, the loop will be executed atleast once
		int m=1;
		do {
			System.out.println("rahul");
			m++;
		}while (m<=-5);
	}

}
