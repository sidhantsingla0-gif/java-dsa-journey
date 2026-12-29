class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        int[] need = new int[128];
        int requiredDistinct = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (need[c] == 0) {
                requiredDistinct++;
            }
            need[c]++;
        }

        int left = 0;
        int formed = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char rChar = s.charAt(right);
            need[rChar]--;
            if (need[rChar] == 0) {
                formed++;
            }

            while (formed == requiredDistinct) {
                int windowLen = right - left + 1;
                if (windowLen < minLen) {
                    minLen = windowLen;
                    start = left;
                }

                char lChar = s.charAt(left);
                need[lChar]++;
                if (need[lChar] > 0) {
                    formed--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}