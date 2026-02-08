//
import java.util.Scanner;

import TicTacToe.TicTacToe;

public class Main {
	public static Scanner sc = new Scanner(System.in);
	public static boolean enterX() {
		System.out.print("\nEnter the position of X:");
		String index = sc.nextLine();
		byte repeat =  TicTacToe.fill(index,'X');
		if(repeat == 2) {
			return enterX();
		}
		if(repeat == 1) {
			return true;
		}
		return false;
	}
	public static boolean enterO() {
		System.out.print("\nEnter the position of O:");
		String index = sc.nextLine();
		byte repeat = TicTacToe.fill(index,'O');
		if(repeat == 2) {
			return enterO();
		}
		if(repeat == 1) {
			return true;
		}
		return false;
	}
	
	public static void main(String[] args) {
		
			System.out.println("What dimension would want to play: ");
			TicTacToe.dimension = sc.nextInt();
			sc.nextLine();
			TicTacToe.box = new char[TicTacToe.dimension][TicTacToe.dimension];
			for(int i=0; i<TicTacToe.dimension; i++){
				for(int j=0; j<TicTacToe.dimension; j++) {
					TicTacToe.box[i][j] = '~';
				}
			}
			TicTacToe.boxPrint(TicTacToe.box);
			while(true) {
				if(enterX()||enterO()) {
					break;
				}
			}
		
		
	}
}
