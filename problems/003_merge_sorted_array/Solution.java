import java.util.Arrays;

public class Solution {

    public int[] merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int write = m + n - 1;

        while (p2 >= 0) {
            if (nums1[p1] >= 0 && nums1[p1] > nums2[p2]) {
                nums1[write] = nums1[p1];
                p1--;
            } else {
                nums1[write] = nums2[p2];
                p2--;
            }
            write--;
        }

        return nums1;
    }
    
    public static void main (String[] args) {
        Solution sol = new Solution();

        System.out.println(Arrays.toString(sol.merge(new int[]{1,2,3,0,0,0}, 3, new int[]{2,5,6}, 3))); // Expected: [1,2,2,3,5,6]
    }
}
