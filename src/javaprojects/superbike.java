package javaprojects;

class Superbike
{
	String model;
	String engine;
	String topspeed;
	int price;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Superbike S1 = new Superbike();
		S1.model ="kawasaki z650"; S1.engine  ="649cc"; S1.topspeed ="210kmph"; S1.price =594000;
		Superbike S2 = new Superbike();
		S2.model ="street triple R"; S2.engine ="765cc"; S2.topspeed ="225kmph"; S2.price =884000;
		Superbike S3 = new Superbike();
		S3.model ="Ducati"; S3.engine ="955cc"; S3.topspeed ="257kmph"; S3.price =1700000;
		System.out.println(S1.model+" "+S1.engine+" "+S1.topspeed+" "+S1.price);
		System.out.println(S2.model+" "+S2.engine+" "+S2.topspeed+" "+S2.price);
		System.out.println(S3.model+" "+S3.engine+" "+S3.topspeed+" "+S3.price);
		
		 		

	}
 
}
