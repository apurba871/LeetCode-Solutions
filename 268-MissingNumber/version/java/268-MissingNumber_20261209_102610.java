// Last updated: 12/9/2026, 10:26:10 AM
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
21        /*
22        int n = nums.length;
23        int sum = n * (n + 1) / 2;
24        //int numSum = Arrays.stream(nums).sum();
25        int numSum = 0;
26        for (int i : nums)
27            numSum += i;
28        return sum - numSum;
29        */
30
31        //optimal soln
32        //using xor
33        int numXor = 0;
34        for (int i : nums)
35            numXor ^= i;
36        int xor = 0;
37        for (int i = 1; i <= nums.length; ++i)
38            xor ^= i;
39        return xor ^ numXor;
40    }
41}