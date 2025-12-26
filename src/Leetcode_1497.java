public class Leetcode_1497 {
    class Solution {
        public boolean canArrange(int[] arr, int k) {
            if (arr.length % 2 != 0) return false;
            int[] counter = new int[k];
            for (int i = 0; i < k; ++i) {
                counter[i] = 0;
            }
            for (int i = 0; i < arr.length; ++i) {
                int remainder = arr[i] % k;
                if (remainder < 0) {
                    remainder += k;
                }
                int check = k - remainder;
                if (check == k) check = 0;
                if (counter[check] == 0) {
                    counter[remainder]++;
                } else {
                    counter[check]--;
                }
            }
            for (int i = 0; i < k; ++i) {
                if (counter[i] != 0) return false;
            }
            return true;
        }
    }
}
