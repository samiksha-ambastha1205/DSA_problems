class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }

        int k = 1;
        int insert = nums[0];

        for (int i = 1; i < n; i++) {
            if (nums[i] != insert) {
                insert = nums[i];
                nums[k++] = nums[i];
            }
        }

        return k;
    }
}
