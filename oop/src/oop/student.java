package oop;

public class student {
	 String name;
	    int age;
	    String course;

	    void setDetails(String n, int a, String c) {
	        name = n;
	        age = a;
	        course = c;
	    }

	    void displayDetails() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Course: " + course);
	    }

	    public static void main(String[] args) {
	        student s1 = new student(); 
	        s1.setDetails("John", 20, "Computer Science");
	        s1.displayDetails();
}
}
