import java.util.Scanner;

import Ship.Ship;

public class Main2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of rows and column;");
		int row = sc.nextInt();
		int column = sc.nextInt();
		sc.nextLine();
		Ship s1 = new Ship(row, column);
		for(int i = 1; i<=5; i++) {
			System.out.print("\nEnter Ship index:");
			String index = sc.nextLine();
			s1.insert(index);
		}
		System.out.println("Find the Ships");
		s1.find();
		for(int i=0; i<=5;i++) {
			System.out.println("Enter the Attack position: ");
			String AttackPosition = sc.nextLine();
			s1.attack(AttackPosition);
		}
		s1.finalPlay();
	}
}
