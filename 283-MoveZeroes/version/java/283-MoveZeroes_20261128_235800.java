// Last updated: 11/28/2026, 11:58:00 PM
1class Solution {
2    public void moveZeroes(int[] nums) {
3        /* brute force 
4        int nz = 0;
5        for (int i : nums) {
6            if (i != 0)
7                nz++;
8        }
9        int[] tmp = new int[nz];
10        int idx = 0;
11        for (int i : nums) {
12            if (i != 0)
13                tmp[idx++] = i;
14        }
15        for (int i = 0; i < nums.length; ++i) {
16            if (i < idx)
17                nums[i] = tmp[i];
18            else 
19                nums[i] = 0;
20        }
21        */
22        int j = -1;
23        int n = nums.length;
24        for (int i = 0; i < n; ++i) {
25            if (nums[i] == 0) {
26                j = i;
27                break;
28            }
29        }
30        for (int i = j + 1; i < n && j != -1; ++i) {
31            if (nums[i] != 0) {
32                int tmp = nums[i];
33                nums[i] = 0;
34                nums[j] = tmp;
35                j++;
36            }
37        }
38    }
39}