package com.sample;
public class Employee {

String Empname;
double Empsal;
String companyName;
Employee(String Empname,double Empsal, String companyName) {
	this.Empname=Empname;
	this.Empsal=Empsal;
	this.companyName= companyName;
}
void display() {
	System.out.println("1stName:"+Empname);
	System.out.println("Sal:"+Empsal);
	System.out.println("companyName:"+companyName);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Employee e1 = new Employee("shiva",1000,"infosys");	
Employee e2 = new Employee("rahul",2000,"wipro");	
Employee e3 = new Employee("sandhya",3000,"tcs");
 e1.display();
 e2.display();
 e3.display();
}
}