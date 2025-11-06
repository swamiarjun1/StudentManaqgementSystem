package com.studentapp;

public class Main {

	public static void main(String[] args) {

		System.out.println("******* Student Management System *******");
		System.out.println("******* Welcome *******");
		
		Student s1 ;
		s1=new Student("Kajal T", 25, "S-12"); 
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("DSA");
		s1.enrollCourse("C#");
		System.out.println(s1);
		
//		s1.printStudentInfo();
		
		Student s2=new Student("Uday", 24, "S-11"); 
		s2.enrollCourse("Java");
		System.out.println(s2);
		
		Student s3=new Student("Rity", 27, "S-13"); 
		s3.enrollCourse("DevOps");
		System.out.println(s3);
		
		
	}
	


}
