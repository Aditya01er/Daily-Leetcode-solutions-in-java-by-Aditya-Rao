
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        java.util.Arrays.sort(freq);

        int ans = 0;

        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }
}
