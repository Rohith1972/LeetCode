class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = prerequisites.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        Queue<Integer> q = new LinkedList<>();
        int[] indegree = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int j : adj.get(i)){
                indegree[j]++;
            }
        }
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        int p = 0;
        int cnt = 0;
        int[] topo = new int[numCourses];
        while(!q.isEmpty()){
            int node = q.poll();
            topo[p++] = node;
            cnt++;
            for(int i : adj.get(node)){
                indegree[i]--;
                if(indegree[i] == 0){
                    q.add(i);
                }
            }
        }
        if(cnt == numCourses){
            return topo;
        }
        return new int[0];
    }
}