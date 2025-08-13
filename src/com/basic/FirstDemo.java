package com.basic;

public class FirstDemo {
public static void main(String[] args) {
	int i1= 2147482341;
	long l1= 24239434372414l;
	float f1= 453.5432f;
	double d1= 324.4222;
	char c1= 'n';
	boolean bb=true;
	byte b1= 122;
	
	System.out.println("Integer value :" +i1);
	System.out.println("long value :" +l1);
	System.out.println("float value :" +f1);
	System.out.println("double value :" +d1);
	System.out.println("char value :" +c1);
	System.out.println("boolean value :" +bb);
	System.out.println("byte value :" +b1);
	
	System.out.println("Size of Integer is :" +Integer.BYTES+ "Bytes");
	System.out.println("Size of Long is :" +Long.BYTES+ "Bytes");
	System.out.println("Size of float is :" +Float.BYTES+ "Bytes");
	System.out.println("Size of double is :" +Double.BYTES+ "Bytes");
	System.out.println("Size of char is :" +Character.BYTES+ "Bytes");
	System.out.println("Size of byte is :" +Byte.BYTES+ "Bytes");
	
	
}

}
