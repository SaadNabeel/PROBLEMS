class Array2D {
    static int numNonZeroRows(int[][] array2D) {
        int count = 0;
        for (int[] row : array2D) {
            boolean nonZero = true;
            for (int value : row) {
                if (value == 0) {
                    nonZero = false;
                    break;
                }
            }
            if (nonZero) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] array2D = {{1, 2, 3}, {0, 5, 6}, {7, 8, 9}};
        System.out.println(numNonZeroRows(array2D));
    }
}
