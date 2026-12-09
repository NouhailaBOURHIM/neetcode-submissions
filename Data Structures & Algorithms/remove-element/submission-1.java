class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        int start=0;
        int last=nums.length-1;
        while(start<=last){
            if(nums[start]==val){
                nums[start]=nums[last];
                last--;
            }
            else{
                count++;
                start++;
            }
        }
        return count;
    }
}