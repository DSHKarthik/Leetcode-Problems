import java.util.*;
class Solution {
    public int maximumGap(int[] nums) {
        int currentgap=0;
        int maxgap=0;
        Arrays.sort(nums);
        for(int i=1; i<nums.length; i++){
            currentgap=nums[i]-nums[i-1];
            if(currentgap>maxgap){
                maxgap=currentgap;
            }
        }
        return maxgap;
    }
}