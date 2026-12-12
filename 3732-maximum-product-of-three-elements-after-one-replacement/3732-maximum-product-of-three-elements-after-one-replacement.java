class Solution {
    public long maxProduct(int[] nums) {
        int po=100000;
        int ne=-100000;
        int n=nums.length;
        Arrays.sort(nums);
        long m1=(long)nums[n-1]*nums[n-2];
        long m2=(long)nums[0]*nums[1];
        long m3=(long)nums[0]*nums[n-1];
        if(m1<=0){
            m1*=ne;
        }else{
            m1*=po;
        }
        if(m2<=0){
            m2*=ne;
        }else{
            m2*=po;
        }
        if(m3<0){
            m3*=ne;
        }else{
            m3*=po;
        }
        return Math.max(m1,Math.max(m2,m3));
    }
}