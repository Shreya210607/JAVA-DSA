class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        Arrays.sort(nums);
        List<Integer> result = new ArrayList<>();
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] >= target) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        while (low < nums.length && nums[low] == target) {

            result.add(low);
            low++;
        }
        return result;
    }
}
