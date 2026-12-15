class Solution {
    public List<Integer> getRow(int rowIndex) 
    {
        List<List<Integer>> result = new ArrayList<>();
        for(int i =0;i<=rowIndex;i++)
        {
            List<Integer> row = new ArrayList<>();
            for(int j =0;j<i+1;j++)
            {
                if(j==0||j==i)
                {
                    row.add(1);
                }
                else
                {
                    List<Integer> prevRow = result.get(i-1);
                    row.add(prevRow.get(j)+prevRow.get(j-1));
                }

            }
            result.add(row);
        }
        return result.get(rowIndex);
        
    }
}