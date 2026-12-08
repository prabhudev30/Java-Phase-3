import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums1) counts.put(value, counts.getOrDefault(value, 0) + 1);
        int[] temp = new int[Math.min(nums1.length, nums2.length)];
        int size = 0;
        for (int value : nums2) {
            int count = counts.getOrDefault(value, 0);
            if (count > 0) {
                temp[size++] = value;
                counts.put(value, count - 1);
            }
        }
        return Arrays.copyOf(temp, size);
    }
}
