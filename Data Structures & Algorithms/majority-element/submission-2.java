class Solution {
    public int majorityElement(int[] nums) {

        Arrays.sort(nums);
        int freq = 1; int res = nums[0];

        for(int i = 1; i<nums.length; i++){
            if (nums[i] == nums[i-1]){
                freq += 1; 
            }
            
            else{
                freq = 1;
                res = nums[i];
            }

            if (freq > nums.length/2){
                return res;
            }

            
        }

        return res;

    }
}