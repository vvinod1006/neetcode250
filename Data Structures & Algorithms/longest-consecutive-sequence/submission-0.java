class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashMap<Integer,Boolean> map = new HashMap<>();

        for(int x: nums){
            map.put(x,Boolean.FALSE);
        }
        int longestLength = 0;
        for(int num : nums){
            
            int currLength = 1;
            int nextNum = num +1;
            while(map.containsKey(nextNum) && map.get(nextNum) == false){
                currLength ++;
                map.put(nextNum , Boolean.TRUE);
                nextNum++;
            }

            int prevNum = num - 1;
            while(map.containsKey(prevNum) && map.get(prevNum) == false){
                currLength ++;
                map.put(prevNum , Boolean.TRUE);
                prevNum --;
            }
            longestLength = Math.max(longestLength , currLength);

        }
        return longestLength;
        
    }
}
