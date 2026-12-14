class Solution {
    public void rotate(int[] nums, int k) 
    {
        int n = nums.length;
        if(n==0) return;
        k=k%n;
        //reverse the whole array 
        for(int i =0;i<n/2;i++)
        {
         int temp = nums[i];
         nums[i]=nums[n-i-1];
         nums[n-i-1]=temp;
        }

        //reverse first k elements
        for(int i =0;i<k/2;i++)
        {
            int temp = nums[i];
            nums[i]=nums[k-i-1];
            nums[k-i-1]=temp;
        }

        //reverse last n-k elements
        for(int i =k;i<k+(n-k)/2;i++)
        {
            int temp = nums[i];
            nums[i]=nums[n-(i-k)-1];
            nums[n-(i-k)-1]=temp;
        } 

    }
}