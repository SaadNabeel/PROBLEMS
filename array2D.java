public class array2D {

static boolean isNonZeroRow(int r, int[][] array2D) {

for (int c = 0; c < array2D[r].length; c++) {

if (array2D[r][c] == 0) return false;

}

return true;

}

public static void main(String[] args) {
	int[][] test = {{1, 2, 3}, {0, 5, 6}, {7, 8, 9}};
	System.out.println(isNonZeroRow(0, test)); // true
	System.out.println(isNonZeroRow(1, test)); // false
}

}
