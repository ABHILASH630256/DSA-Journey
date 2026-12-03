class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
           int k=0;
        int f=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                f++;
            }
            else{
                if(f>k){
                    k=f;
                }
                f=0;
            }
        }
        if(f>k){
            k=f;
        }
        return k;
    }
    
}