class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] ok = new boolean[128][128];
        for (char[] m : mappings) ok[m[0]][m[1]] = true;

        int n = s.length(), k = sub.length();
        for (int i = 0; i + k <= n; i++) {
            int j = 0;
            while (j < k && (sub.charAt(j) == s.charAt(i + j)
                    || ok[sub.charAt(j)][s.charAt(i + j)])) j++;
            if (j == k) return true;
        }
        return false;
    }
}