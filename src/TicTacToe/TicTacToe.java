package TicTacToe;

public class TicTacToe {
	public static char[][] box;
	public static int dimension;
	public static void boxPrint(char[][] array) {
		for(char[] ele1:array) {
			for(char ele: ele1) {
				System.out.print(ele+" ");
			}
			System.out.println();
		}
	}
	public static boolean drawCheck(char[][] array) {
		int num=0;
		
		for(char[] ele1:array) {
			for(char ele: ele1) {
				if(ele!='~') {
					num+=1;
				};
			}
		}
		if(num==9) {
			return true;
		}
		else {
			return false;
		}
	}
	public static byte fill(String index,char ele) {
		String[] indexArray = index.split(" ");
		int index1 = Integer.parseInt(indexArray[0]);
		int index2 = Integer.parseInt(indexArray[1]);
		if(box[index1-1][index2-1] == '~') {
			box[index1-1][index2-1] = ele;
			boxPrint(box);
			byte x;
			if(check(ele)) {
				x=1;
			}
			else {
				x=0;
			}
			return x;
		}
		else {
			System.out.println("It is already filled!!!");
			return 2;
		}
		
	}
	
	public static boolean check(char ele) {
		boolean diagonal = true;
		boolean antidiagonal = true;
		for(int i=0; i<dimension; i++) {
			boolean horizontal = true;
			boolean vertical = true;
			for(int j=0; j<dimension-1; j++) {
				if(box[i][j]!=ele) {
					horizontal=false;
				}
				if(box[j][i]!= ele) {
					vertical = false;
				}
			}
			if(horizontal||vertical) {
				System.out.println(ele+" Wins");
				return true;
			}
			if(box[i][i]!=ele) {
				diagonal = false;
			}
			if(box[i][dimension-1-i]!=ele) {
				antidiagonal=false;
			}
		}
		if(diagonal||antidiagonal) {
			System.out.println(ele+" Wins");
			return true;
		}
		if(drawCheck(box)) {
			System.out.println ( "It's a Draw");
			return true;
		}
		else {
			System.out.println ("");
			return false;
		}
	}
}
