package Ship;
import java.util.Arrays;

public class Ship {
	static char[][] ship =  new char[1][];
	static char[][] arr = new char[1][];
	static char[][] finalship = new char[1][];
	public Ship(int row, int column) {
		ship = new char[row][column];
		arr =  new char[row][column];
		finalship = new char[row][column];
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				ship[i][j]='~';
				arr[i][j]='~';
				finalship[i][j]='~';
			}
			System.out.println(Arrays.toString(ship[i]));
		}
	}
	public void insert(String index) {
		String[] indexArray = index.trim().split("\\s+");
		int row = Integer.parseInt(indexArray[0])-1;
		int column = Integer.parseInt(indexArray[1])-1;
		ship[row][column] = 's';
		finalship[row][column] = 's';
//		System.out.print(""+row+column);
		for(int i = 0;i<ship.length;i++) {
			System.out.println(Arrays.toString(ship[i]));
		}
	}
	public void find() {
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		for(int i = 0;i<arr.length;i++) {
			System.out.println(Arrays.toString(arr[i]));
		}
	}
	public void attack(String index) {
		String[] indexArray = index.trim().split("\\s+");
		int row = Integer.parseInt(indexArray[0])-1;
		int column = Integer.parseInt(indexArray[1])-1;
		if(ship[row][column]=='s') {
			arr[row][column]='s';
		}
		else {
			arr[row][column]='m';
			finalship[row][column] = 'm';
		}
		for(int i = 0;i<arr.length;i++) {
			System.out.println(Arrays.toString(arr[i]));
		}
	}
	public void finalPlay() {
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		for(int i = 0;i<arr.length;i++) {
			System.out.println(Arrays.toString(finalship[i]));
		}
	}
}