class Solution {
    public int firstMissingPositive(int[] nums) {
        // Arrays.sort(nums);
        // int number = 1; 
        // for(int num : nums){
        //     if(num > 0 ){
        //         if(num == number){
        //             number++;
        //         }else if(num > number){
        //             return number;
        //         }
        //     }
        // }
        
        // return number;

        HashSet<Integer> set = new HashSet<>();
        int max = 0;
        for(int num : nums){
            set.add(num);
            if(num > max){
                max = num;
            }
        }
        int i = 1;
        while(i<max){
            if(!set.contains(i)){
                return i;
            }
            i++;
        }
        return max + 1;
    }
}