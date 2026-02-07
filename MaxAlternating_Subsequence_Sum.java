import java.util.Arrays;

public class MaxAlternating_Subsequence_Sum {
    
    static long[][] dp = new long[100001][2];
    public static long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        
        for(long[] row : dp ){
            Arrays.fill(row,-1);
        }
        return solve(nums, 0, true, n);
    }
    private static long solve(int[] nums, int i, boolean flag, int n){
        if(i >= n){
            return 0;
        }
        int f = flag ? 1 : 0;
        if(dp[i][f] != -1){
            return dp[i][f];
        }
        long skip = solve(nums, i+1, flag, n);
        long val = nums[i];
        if(flag != true){
            val = -val;
        }
        long take = solve(nums, i+1, !flag, n) + val;
        return dp[i][f] = Math.max(skip, take);

    }
    public static void main(String[] args){
        int[] nums = {4,2,5,3};
        System.out.println(maxAlternatingSum(nums));
    }
}

