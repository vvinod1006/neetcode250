class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
           int number = 1;
        
         
        for(int num : nums){
            if(num > 0 ){
                if(num == number){
                    number++;
                }else if(num > number){
                    return number;
                }
            }
        }
        
        return number;
    }
}