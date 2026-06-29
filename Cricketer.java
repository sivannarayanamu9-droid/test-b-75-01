package com.javaintro;

public class Cricketer {
	int jerseyNo;
	String cricketerName;
	static int countryId=91;
	static String countryName="India";
	//instance block
	{
		System.out.println("instance block calling");
	}
	public static void main(String[] args)
	{
		System.out.println("main method strated");
		Cricketer msd=new Cricketer();
		msd.jerseyNo=7;
		msd.cricketerName="mahendra singh dhoni";
		System.out.println("object 1 information");
		System.out.println("Country Id :"+countryId);
		System.out.println("Country Name :"+countryName);
		System.out.println("Jersey number :"+msd.jerseyNo);
		System.out.println("Cricketer Name :"+msd.cricketerName);
		
		
		Cricketer kohli=new Cricketer();
		kohli.jerseyNo=17;
		kohli.cricketerName="virat kohli";
		System.out.println("object 2 information");
		System.out.println("Country Id :"+countryId);
		System.out.println("Country Name :"+countryName);
		System.out.println("Jersey number :"+kohli.jerseyNo);
		System.out.println("Cricketer Name :"+kohli.cricketerName);
		
		Cricketer shiva=new Cricketer();
		shiva.jerseyNo=78;
		shiva.cricketerName="shiva";
		countryId=99;
		countryName="Bharath";
		System.out.println("object 3 information");
		System.out.println("Country Id :"+countryId);
		System.out.println("Country Name :"+countryName);
		System.out.println("Jersey number :"+shiva.jerseyNo);
		System.out.println("Cricketer Name :"+shiva.cricketerName);
		
		
		
	}

}
