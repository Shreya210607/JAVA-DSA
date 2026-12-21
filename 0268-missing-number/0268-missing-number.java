class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i = -1 ;i<nums.length-1;i++){
            if(nums[i+1]!=i+1){
                return i+1;
            }
            if(nums[i+1]==nums.length-1){
                return nums.length;
            }
        }
        return 0;
    }
}