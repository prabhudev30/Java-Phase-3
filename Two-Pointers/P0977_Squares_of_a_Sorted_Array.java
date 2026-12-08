class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        int left = 0, right = n - 1;
        for (int write = n - 1; write >= 0; write--) {
            int a = nums[left] * nums[left];
            int b = nums[right] * nums[right];
            if (a > b) {
                answer[write] = a;
                left++;
            } else {
                answer[write] = b;
                right--;
            }
        }
        return answer;
    }
}
