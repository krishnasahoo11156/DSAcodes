class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long p1 = 1L * nums[0] * nums[1];
        long p2 = 1L * nums[n - 1] * nums[n - 2];
        long p3 = 1L * nums[0] * nums[n - 1];

        long best = Math.max(
            Math.abs(p1),
            Math.max(Math.abs(p2), Math.abs(p3))
        );

        return best * 100000L;
    }
}