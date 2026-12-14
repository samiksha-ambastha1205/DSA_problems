import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) {
            return result;
        }

        int row = matrix.length;
        int column = matrix[0].length;
        int top = 0;
        int bottom = row - 1;
        int left = 0;
        int right = column - 1;

        while (top <= bottom && left <= right) {
            // 1. Left to right across top row
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;

            // 2. Top to bottom down right column
            for (int rows = top; rows <= bottom; rows++) {
                result.add(matrix[rows][right]);
            }
            right--;

            // 3. Right to left across bottom row
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }

            // 4. Bottom to top up left column
            if (left <= right) {
                for (int rows = bottom; rows >= top; rows--) {
                    result.add(matrix[rows][left]);
                }
                left++;
            }
        }

        return result;
    }
}
