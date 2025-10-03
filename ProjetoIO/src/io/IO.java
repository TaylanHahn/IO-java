package io;

import java.util.Scanner;

public class IO {
    private static Scanner scan = new Scanner(System.in);

	public static void print(Object obj) {
		System.out.print(obj);
	}

	public static void println(Object obj) {
		System.out.println(obj);
	}

	public static void println() {
		System.out.println();
	}
	
	public static String readln() {
		return scan.nextLine();
	}
	
	public static String readln(String prompt) {
		System.out.print(prompt);
		return scan.nextLine();
	}
	
}//IO.
