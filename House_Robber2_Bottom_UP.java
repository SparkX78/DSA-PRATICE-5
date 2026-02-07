import java.util.*;
public class House_Robber2_Bottom_UP {
    public static int house_robber(int[] nums){
        int n = nums.length;
        
        int[] dp = new int[n+1];
        Arrays.fill(dp, 0);
        for(int i = 1; i <= n-1; i++){
            int take = nums[i-1] + (i-2 >= 0 ? dp[i-2] : 0);
            int skip = dp[i-1];
            dp[i] = Math.max(take, skip);

        }
        int result1 =  dp[n-1];
        Arrays.fill(dp, 0);
        
        for(int i = 2; i <= n; i++ ){
            int take = nums[i-1] + (i-2 >= 0 ? dp[i-2] : 0);
            int skip = dp[i-1];
            dp[i] = Math.max(take, skip);
        }
        int result2 = dp[n];

        return Math.max(result1, result2);


    }
    public static void main(String[] args){
        int[] nums = {2,3,2};
        System.out.println(house_robber(nums));
    }
}
