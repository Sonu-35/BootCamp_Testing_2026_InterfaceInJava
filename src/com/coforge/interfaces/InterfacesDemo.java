package com.coforge.interfaces;

interface FirstInterface{
	public void myMethod();
}

interface SecondInterface{
	public void myOtherMethod();
}

class DemoClass implements FirstInterface, SecondInterface{
	public void myMethod() {
		System.out.println("Text in my method");
	}
	
	public void myOtherMethod() {
		System.out.println("Text in my other method");
	}
}

public class InterfacesDemo {

	public static void main(String[] args) {
		DemoClass myObj = new DemoClass();
		myObj.myMethod();
		myObj.myOtherMethod();

	}

}
