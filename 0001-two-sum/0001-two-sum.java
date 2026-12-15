class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0 ; i<nums.length; i++){
            for(int j = i+1 ; j<nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i,j};
                } 
            }
        }
        return new int[]{}; // No Solution Found.
    }
}


// Initially I was thinking that sort array first and after that perform algorithms.
// And also realize instead of using manual increase of pointer, we did it automatically, because I am doint in for loop.