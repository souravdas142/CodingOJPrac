class Solution {
    
    public int solve(int[] val, int[] wt, int w, int index) {
        
        if(index<0) return 0;
        int take = 0;
        if(w>=wt[index])
            take = val[index]+solve(val,wt,w-wt[index],index-1);
        int notTake = solve(val,wt,w,index-1);
        
        return Math.max(take,notTake);
    }
    
    public int solve2(int[] val, int[] wt, int w, int index,int[][] dp) {
        
        if(index<0) return 0;
        
        if(dp[index][w]!=-1) return dp[index][w];
        
        int take = 0;
        if(w>=wt[index])
            take = val[index]+solve2(val,wt,w-wt[index],index-1,dp);
        int notTake = solve2(val,wt,w,index-1,dp);
        
        return dp[index][w] = Math.max(take,notTake);
    }
    
    
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        
        int n = wt.length;
        int index = n-1;
      //  int ans = solve(val,wt,W,index);
        int[][] dp = new int[n+1][W+1];
        for(int i = 0;i<=n;i++) {
            Arrays.fill(dp[i],-1);
        }
        int ans = solve2(val,wt,W,index,dp);
        return ans;
        
    }
}
