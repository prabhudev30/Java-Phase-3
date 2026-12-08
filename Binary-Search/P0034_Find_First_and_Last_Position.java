class Solution {
    public int[] searchRange(int[] nums, int target) {
        return new int[]{bound(nums, target, false), bound(nums, target, true)};
    }

    private int bound(int[] nums, int target, boolean upper) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target || (!upper && nums[mid] == target)) right = mid;
            else left = mid + 1;
        }
        int index = upper ? left - 1 : left;
        return index >= 0 && index < nums.length && nums[index] == target ? index : -1;
    }
}
