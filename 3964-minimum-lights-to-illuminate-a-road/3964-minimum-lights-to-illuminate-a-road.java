class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int []visit = new int[n];

        for(int i = 0;i < n;i++){
            if(lights[i] > 0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1,i+lights[i]);

                visit[l] += 1;
                if(r+1 < n ){
                    visit[r+1] -= 1;
                }
            }
        }

        int ans = 0;
        int currSum = 0;

        for(int i = 0;i < n;i++){

            currSum += visit[i];

            if(currSum == 0){
                ans++;

                currSum++;

                int r = Math.min(n-1,i+2);
                if(r + 1 < n){
                    visit[r+1] -= 1;
                }
            }
        }

        return ans;


        
    }
   
}