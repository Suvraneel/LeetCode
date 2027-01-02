class Solution {
    public int secondHighest(String s) {
        int[] d = new int[10];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int x = s.charAt(i) - '0';
            if (x < 10 && x >= 0)
                d[x]++;
        }
        boolean found = false;
        for (int i = 9; i >= 0; i--)
            if (d[i] > 0)
                if (found)
                    return i;
                else
                    found = true;
        return -1;
    }
}