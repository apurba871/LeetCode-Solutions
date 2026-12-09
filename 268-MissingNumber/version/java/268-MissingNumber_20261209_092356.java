// Last updated: 12/9/2026, 9:23:56 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3        //using hashing
4        /*
5        int[] arr = new int [nums.length + 1];
6        for (int i = 0; i < nums.length + 1; ++i) {
7            arr[i] = -1;
8        }
9        for (int i = 0; i < nums.length; ++i) {
10            arr[nums[i]] = 1;
11        }
12        for (int i = 0; i < nums.length + 1; ++i) {
13            if (arr[i] == -1)
14                return i;
15        }
16        return 0;
17        */
18
19        //optimal soln
20        //using sum
21        int n = nums.length;
22        int sum = n * (n + 1) / 2;
23        //int numSum = Arrays.stream(nums).sum();
24        int numSum = 0;
25        for (int i : nums)
26            numSum += i;
27        return sum - numSum;
28    }
29}