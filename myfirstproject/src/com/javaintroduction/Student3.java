package com.javaintroduction;

public class Student3 {
	 int id;
	{
		count++;
		id=count;
	}
	static int count =100;

	public static void main(String[] args) {
		System.out.println("main method started ");
		Student3 sahiti=new Student3();
		System.out.println(sahiti.id);
		Student3 meghana=new Student3();
		System.out.println(meghana.id);
		
		System.out.println(sahiti.id);
	}

}
