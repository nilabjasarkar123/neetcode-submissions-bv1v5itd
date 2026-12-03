class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int n = prerequisites.length;
        for(int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        int[] indeg = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.get(v).add(u);
            indeg[u]++;
        }
        for(int i = 0; i < numCourses; i++) {
            if(indeg[i] == 0) q.offer(i);
        }
        int count = 0;
        if(q.isEmpty()) return false;
        while(!q.isEmpty()) {
            int front = q.poll();
            count++;
            for(int ngbr : adj.get(front)) {
                indeg[ngbr]--;
                if(indeg[ngbr] == 0) q.offer(ngbr);
            }
        }
        return count == numCourses;

    }
}
