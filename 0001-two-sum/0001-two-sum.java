class Solution {
    public int[] twoSum(int[] nums, int target) {


        HashMap<Integer, Integer> seen = new HashMap<>(nums.length);

        for(int i = 0 ; i < nums.length; i++){
            Integer prev = seen.get(target - nums[i]); // one lookup..
            if(prev != null){
                return new int[]{prev,i};
            }
            seen.put(nums[i],i);// After checking, no self pair.
        }

        return new int[]{-1,-1};
        
    }
}