package javaprojects;

public class method1 {
	String name,company;
	int sal;
	 
	void details()
	{
		System.out.println(this.name);
		System.out.println(this.company);
		System.out.println(this.sal);
		
	}
	public static void main(String args[]) {
		method1 m1=new method1();
	m1.name="rahul";m1.company="tcs";m1.sal=30000;
	method1 m2=new method1();
	m2.name="rohit";m2.company="wipro";m2.sal=27000;
	 
	 m1.details();
	 m2.details();
	}

}
