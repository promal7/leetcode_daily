class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            int val = Math.abs(nums[i]);

            if (val > max1) {
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max2 = val;
            }
        }

        long ans = (long) max1 * max2 * 100000;
        return ans;
    }
}