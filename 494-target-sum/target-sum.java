class Solution {
    int ways = 0;
    
    void solve(int[] arr, int i, int cursum, int target){
        if(i>=arr.length){
            if(cursum==target){
                ways++;
                
            }
            return;
        }
        solve(arr,i+1,cursum + arr[i],target);
        solve(arr,i+1,cursum-arr[i],target);

    }
    public int findTargetSumWays(int[] nums, int target) {
        ways=0;
        solve(nums,0,0,target);
        return ways;
    }
}