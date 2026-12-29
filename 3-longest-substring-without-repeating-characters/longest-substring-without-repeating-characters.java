class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] ch = s.toCharArray();
        int n = ch.length;

        int origCount = 0;
        int i = 0;

        for (int j = 0; j < n; j++) {
            for (int k = i; k < j; k++) {
                if (ch[k] == ch[j]) {
                    i = k + 1;
                    break;
                }
            }
            origCount = Math.max(origCount, j - i + 1);
        }

        return origCount;
    }
}