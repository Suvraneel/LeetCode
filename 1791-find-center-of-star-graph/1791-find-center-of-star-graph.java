class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        boolean[] vis = new boolean[n + 2];
        for (int[] e : edges) {
            if (vis[e[0]])
                return e[0];
            if (vis[e[1]])
                return e[1];
            vis[e[0]] = true;
            vis[e[1]] = true;
        }
        return 0;
    }
}