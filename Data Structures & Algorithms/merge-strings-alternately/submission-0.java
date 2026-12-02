class Solution {
    public String mergeAlternately(String word1, String word2) {
        char [] string1 = word1.toCharArray();
        char [] string2 = word2.toCharArray();

        int length = (string1.length<string2.length)?string1.length:string2.length;
        String ans = "";
        for(int i = 0; i < length; i++){
            ans = ans + string1[i] + string2[i];
        }
        int i = length;
        while(i < string1.length){
            ans = ans + string1[i];
            i++;
        }
        i = length;
        while(i < string2.length){
            ans = ans + string2[i];
            i++;
        }
        return ans;
    }
}