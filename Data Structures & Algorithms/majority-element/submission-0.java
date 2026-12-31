class Solution {
    public int majorityElement(int[] nums) {

        Map<Integer, Integer> counter = new HashMap<>();

        for (int i=0;i<nums.length;i++){
            counter.put(nums[i], counter.getOrDefault(nums[i], 0) + 1);
        }

        int maxKey = -1;
        int maxVal = Integer.MIN_VALUE;

        for (Map.Entry<Integer, Integer> entry : counter.entrySet()) {
            if (entry.getValue() > maxVal) {
                maxVal = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        return maxKey;
        
    }
}