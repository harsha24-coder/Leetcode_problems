class Solution {
    public int lengthOfLongestSubstring(String s) {

        char[] ch = s.toCharArray();
        int n = ch.length;

        int origCount = 0;

        for(int i = 0; i < n; i++) {

            int count = 0;
            int j = i;

            while(j < n) {

                int k = i;
                boolean duplicate = false;

                while(k < j) {
                    if(ch[k] == ch[j]) {
                        duplicate = true;
                        break;
                    }
                    k++;
                }

                if(duplicate) {
                    break;
                }

                count++;
                j++;
            }

            origCount = Math.max(count, origCount);
        }

        return origCount;
    }
}