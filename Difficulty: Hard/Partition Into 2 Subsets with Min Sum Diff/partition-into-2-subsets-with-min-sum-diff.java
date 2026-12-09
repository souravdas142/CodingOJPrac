class Solution {
    
    public static int solve3(int[] arr,  int sum) {
    
        // if(sum==0) return true;
        // if(index==0) {
        //     return sum==arr[0];
        // }
    
        int n = arr.length;
        int[][] dp = new int[n][sum+1];
    
        for(int i = 0;i<n;i++) {
            dp[i][0] = 1;
        }
    
        dp[0][arr[0]] = 1;
    
    
    
      for(int index = 1;index<n;index++) {
          for(int sm =1;sm<=sum;sm++) {
            boolean notTake = (dp[index-1][sm]==1);
         //   if(notTake==true) return true;
            boolean take = false;
            if(sm>=arr[index]) {
                take = (dp[index-1][sm-arr[index]]==1);
               // if(take==true) return true;
            }
    
            dp[index][sm] = (take || notTake ) ? 1 : 0;
          }
      }
    
    
    
        int ans = Integer.MAX_VALUE;
        for(int i = 0;i<=sum;i++) {
            if(dp[n-1][i]==1) {
                int sm1 = i;
                int sm2 = Math.abs(sum-sm1);
                int diff = Math.abs(sm1-sm2);
                ans = Math.min(ans,diff);
            }
        }
        
        return ans;
    
    }
    
    public int minDifference(int arr[]) {
        // code here
        int n = arr.length;
        int index = n-1;
        int sum = 0;
        for(int i = 0;i<n;i++) sum+=arr[i];
        int ans = solve3(arr,sum);
        return ans;
    }
}
