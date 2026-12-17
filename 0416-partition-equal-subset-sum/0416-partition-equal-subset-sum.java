class Solution {
    private int solve(int i,int target,int[] arr,int[][] dp){
        if(target==0)return 1;
        if(target<0)return 0;
        if(i==arr.length)return 0;
        if(dp[i][target]!=-1)return dp[i][target];
        int take = solve(i+1, target-arr[i], arr, dp);
        int skip = solve(i+1, target, arr, dp);

        return dp[i][target] = (take + skip >= 1) ? 1 : 0;
    }
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        if(sum%2==1)return false;
        int[][] dp=new int[nums.length+1][sum+1];
        for(int i=0;i<nums.length;i++)Arrays.fill(dp[i],-1);
        int ans=solve(0,sum/2,nums,dp);
        return ans>=1?true:false;
    }
}