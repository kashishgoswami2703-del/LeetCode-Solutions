class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans="";
        if (strs.length == 0) {
          return "";
         } 
        for(int i=0;i<strs[0].length();i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(i>=strs[j].length() || strs[j].charAt(i)!=ch){
                    return ans;
                }
            }
            ans=ans+ch;
        }
        return ans;
    }
  
}