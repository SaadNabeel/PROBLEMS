class Array2D {
    static int rowWithMaxSum(int[][] array2D) {
        if (array2D == null || array2D.length == 0) {
            return -1;
        }

        int maxRow = -1;
        int maxSum = Integer.MIN_VALUE;

        for (int r = 0; r < array2D.length; r++) {
            int sum = 0;
            for (int c = 0; c < array2D[r].length; c++) {
                sum += array2D[r][c];
            }
            if (sum > maxSum) {
                maxSum = sum;
                maxRow = r;
            }
        }

        return maxRow;
    }

    public static void main(String[] args) {
        int[][] array = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Row with max sum: " + rowWithMaxSum(array));
    }
}
