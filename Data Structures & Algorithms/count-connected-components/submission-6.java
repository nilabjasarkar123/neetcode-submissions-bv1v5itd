class Solution {
    void dfs(List<List<Integer>> adj, int i, boolean[] vis) {
        if(vis[i]) return ;
        vis[i] = true;
        for(int node : adj.get(i)) {
            dfs(adj, node, vis);
        }
    }
    public int countComponents(int n, int[][] edges) {
        int count = 0;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++) {
            int u = edges[i][0],
                v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean [] vis = new boolean[n];
        for(int i = 0; i < n; i++) {
            if(!vis[i]) {
                dfs(adj, i, vis);
                count++;
            }
        }
        return count;
    }
}
