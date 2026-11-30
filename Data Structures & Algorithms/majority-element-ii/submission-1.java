class Solution {
    public List<Integer> majorityElement(int[] nums) {
         HashMap<Integer , Integer> map = new HashMap<>();
         for(int num : nums){
            map.put(num , map.getOrDefault(num , 0)+1);
         }   
        ArrayList<Integer> al = new ArrayList<>();
         for(int key : map.keySet()){
            if(map.get(key) > nums.length/3){
                al.add(key);
            }
         }
         return al;
    }
}