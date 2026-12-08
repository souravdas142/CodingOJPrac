class Solution {
    
    public boolean check(int[] arr, long k, long mid) {
        long std = 1L;
        long n = arr.length;
        long books = 0L;
    
        int i = 0;
        while(i<n) {
    
            books += arr[i];
    
            if(books>mid) {
    
                books = arr[i];
                std++;
            }
    
            if(std>k) return false;
    
            i++;
    
    
        }
    
        return true;

    }
    
    public int findPages(int[] arr, int k) {
        // code here
        long n = arr.length;
        long low = 0;
        long high = 0;
        
        if(k>n) return -1;
        
        for(int i = 0;i<n;i++) {
            low = Math.max(low,(long)arr[i]);
            high += (long)arr[i];
        }
        
        if(k==1) return (int)high;
        
        long ans = -1;
        while(low<=high) {
            long mid = low+(high-low)/2L;
            // mid is my maximimum pages to be allocated to some std
            
            if(check(arr,k,mid)) {
                high = mid-1;
                ans=mid;
            }
            else {
                low = mid+1;
            }
        }
        
        
       
        return (int)ans;
    }
}