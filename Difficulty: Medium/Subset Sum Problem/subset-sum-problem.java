class Solution {
    public static boolean solve(int[] arr, int index, int sum) {
        if(index==0) {
            return sum==arr[0];
        }
        
        if(sum==0) return true;
        
        boolean notTake = solve(arr,index-1,sum);
        if(notTake==true) return true;
        boolean take = false;
        if(sum>=arr[index]) {
            take = solve(arr,index-1,sum-arr[index]);
            if(take==true) return true;
        }
        
        return (take || notTake);
    }
    
    public static boolean solve2(int[] arr, int index, int sum, int[][] dp) {
        
        if(sum==0) return true;
        if(index==0) {
            return sum==arr[0];
        }
        
        
        
        if(dp[index][sum]!=-1) return dp[index][sum]==1;
        
        boolean notTake = solve2(arr,index-1,sum,dp);
        if(notTake==true) return true;
        boolean take = false;
        if(sum>=arr[index]) {
            take = solve2(arr,index-1,sum-arr[index],dp);
            if(take==true) return true;
        }
        
        dp[index][sum] = (take || notTake ) ? 1 : 0;
        return (take || notTake);
    }
    
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        int n = arr.length;
        int index = n-1;
        // boolean ans = solve(arr,index,sum);
        int[][] dp = new int[n][sum+1];
         for(int i = 0;i<n;i++) Arrays.fill(dp[i],-1);
        boolean ans = solve2(arr,index,sum,dp);
       
        return ans;
    }
}