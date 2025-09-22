package EncouragementAPP;
import java.util.Scanner;

public class EncouragementAPP {
	static Scanner userinput = new Scanner(System.in);

	public static void main(String[] args) {
		
		// get user input
		String feeling;
		System.out.print("How old are you?");
		int age=userinput.nextInt();
		userinput.nextLine();
		System.out.print("How are you doing today?");
		feeling=userinput.nextLine();
		
		// display messages that relate to the user's input
		if((age>=65 && age<100)&&(feeling.equals("good"))) {System.out.println("I'm glad retirement is treating you well.");}
		if((age<65 && age>13)&&(feeling.equals("bad"))) {System.out.println("Better start working on that pension.");}
		if((age<65 && age>13)&&(feeling.equals("good"))) {System.out.println("Good for you, it gets worse from here.");}
		if((age<13)||feeling.equals("great")) {System.out.println("Soak it in. It won't always be this good.");}
		if((age>=100)||feeling.equals("old")) {System.out.println("Be thankful for the years you've been given.");}
		
	}

}
