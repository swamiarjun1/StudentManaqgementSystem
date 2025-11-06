package com.studentapp;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main2 {
	
	private static List<Student> studentList;

	public static void main(String[] args) {
		
		System.out.println("******* Student Management System *******");
		System.out.println("******* Welcome *******");
		
		
		studentList= new ArrayList<Student>();
		
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.next();
	
		
		
		Student s1 ;
		s1=new Student("Kajal T", 25, "S-12"); 
		s1.enrollCourse("Java");
		s1.enrollCourse("DevOps");
		s1.enrollCourse("DSA");
		s1.enrollCourse("C#");
		System.out.println(s1);
		
//		s1.printStudentInfo();
		
		Student s2=new Student("Uday", 24, "S-10"); 
		s2.enrollCourse("Java");
	
		
		Student s3=new Student("Rity", 27, "S-13"); 
		s3.enrollCourse("DevOps");


		Student s4=new Student("Ajinkya", 22, "S-213"); 
		s4.enrollCourse("DevOps");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		Student result =findStudentById("S-10");
		System.out.println("Result"+result);
		sortbyName();
	}
	
	private static void sortbyName() {
		// TODO Auto-generated method stub
		
		Comparator<Student> studentNameComparator=(o1,o2)->o1.getName().compareTo(o2.getName());
				
		/*
				new Comparator<Student>() {
			
			@Override
			public int compare(Student o1, Student o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		};
		*/
				
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
		
	}

	public static Student findStudentById(String studentId) {
		
		Student result = null;
		try {
		result=studentList.stream().filter(x->x.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No Data found"));
		}
		catch(RuntimeException e)
		{
			System.err.println("Student with ID "+studentId+" Not found!!");
		}
		return result;
	
		
		
		
	}
	


}
