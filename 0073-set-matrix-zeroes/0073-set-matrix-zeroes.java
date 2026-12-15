class Solution {
    public void setZeroes(int[][] matrix) 
    {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean firstColZero = false;

        for(int i = 0; i < m; i++)
        {
            if(matrix[i][0] == 0)
            {
                firstColZero = true;
            }
            for(int j = 1; j < n; j++)
            {
                if(matrix[i][j] == 0)
                {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        for(int i = 1; i < m; i++)
        {
            for(int j = 1; j < n; j++)
            {
                if(matrix[i][0] == 0 || matrix[0][j] == 0)
                {
                    matrix[i][j] = 0;
                }
            }
        }

        if(matrix[0][0] == 0)
        {
            setRow(0, n, matrix);
        }

        if(firstColZero)
        {
            setColumn(0, m, matrix);
        }
    }

    public void setRow(int i, int n, int[][] matrix)
    {
        for(int x = 0; x < n; x++)
        {
            matrix[i][x] = 0;
        }
    }

    public void setColumn(int j, int m, int[][] matrix)
    {
        for(int x = 0; x < m; x++)
        {
            matrix[x][j] = 0;
        }
    }
}
