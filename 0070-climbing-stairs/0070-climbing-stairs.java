class Solution {
    public int climbStairs(int n) {
        int[] arr=new int[n+1];
        arr[0]=1;
        arr[1]=1;
        for(int step=2; step<=n; step++){
            arr[step]=arr[step-1]+arr[step-2];
        }
        return arr[n];
    }
}