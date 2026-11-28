// Last updated: 11/28/2026, 11:19:33 PM
1class Solution {
2    public void reverse(int[] nums, int start, int end) {
3        while (start < end) {
4        int temp = nums[start];
5        nums[start] = nums[end];
6        nums[end] = temp;
7        start++;
8        end--;
9    }
10    }
11    public void rotate(int[] nums, int k) {
12        int size = nums.length;
13        k = k % size;
14        reverse(nums, 0, size - k - 1);
15        //System.out.println(Arrays.toString(nums));
16        reverse(nums, size - k, size - 1);
17        //System.out.println(Arrays.toString(nums));
18        reverse(nums, 0, size - 1);
19        //System.out.println(Arrays.toString(nums));
20    }
21}