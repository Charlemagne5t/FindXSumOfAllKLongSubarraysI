import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        for (int i = 0; i < n - k + 1; i++) {
            int[][] freq = new int[51][2];
            for (int p = 0; p < 51; p++) {
                freq[p][0] = p;
            }
            for (int j = i; j < i + k; j++) {
                freq[nums[j]][1]++;
            }
            Arrays.sort(freq, Comparator.comparingInt((int[] f) -> -f[1]).thenComparing((int[] f) -> -f[0]));

            for (int o = 0; o < x; o++) {
                res[i] += freq[o][0] * freq[o][1];
            }
        }

        return res;
    }
}