class Solution {
    public boolean isBipartite(int[][] graph) {
        Queue<Integer>q=new LinkedList<>();
        HashMap<Integer,Integer>color=new HashMap<>();
        for(int key=0;key<graph.length;key++){
            if(color.containsKey(key)){
                continue;
            }
            q.add(key);
            color.put(key,0);
            while(!q.isEmpty()){
                int rp=q.poll();
                for(int nbrs : graph[rp]){
                    if(!color.containsKey(nbrs)){
                        color.put(nbrs,1-color.get(rp));
                        q.add(nbrs);
                    }
                    else if(color.get(nbrs)==color.get(rp)){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}