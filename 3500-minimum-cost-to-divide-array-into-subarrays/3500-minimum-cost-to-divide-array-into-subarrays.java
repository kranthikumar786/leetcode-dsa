class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1];
        long[] pc = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }
        
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[n] = 0;
        
        for (int i = n - 1; i >= 0; i--) {
            long sc = pc[n] - pc[i];
            for (int j = i; j < n; j++) {
                long c = pc[j + 1] - pc[i];
                dp[i] = Math.min(dp[i], pn[j + 1] * c + (long) k * sc + dp[j + 1]);
            }
        }
        
        return dp[0];
    }
}