class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long minAvg = Long.MAX_VALUE;
        int ans = -1;
        long[] preSum = new long[n];

        preSum[0] = nums[0];
        for (int i = 1; i<n; i++) {
            preSum[i] = preSum[i-1] + nums[i];
        }

        for (int i = 0; i<n; i++) {
            long avgEnd = i == n-1 ? 0 : (preSum[n-1] - preSum[i])/(n-i-1);
            long avgStart = preSum[i]/(i+1);

            long avg = Math.abs(avgStart - avgEnd);
            //System.out.println(avg +" "+ i);
            if (avg < minAvg) {
                minAvg = avg;
                ans = i;
            }
        }

        return ans;
    }
}