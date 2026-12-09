class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int prevMaxNum = 0;
        int maxNum = 0;
        for(int i=0; i < nums.length; i++){
            if(nums[i]==0){
                prevMaxNum=0;
            }
            if(nums[i]==1){
                prevMaxNum++;
                
            }
            if(prevMaxNum >= maxNum){
                maxNum=prevMaxNum;
            }
        }
        return maxNum;
    }
}