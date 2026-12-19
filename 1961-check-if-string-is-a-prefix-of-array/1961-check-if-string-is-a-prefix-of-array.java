class Solution {
    public boolean isPrefixString(String s, String[] words) {
      int i = 0 ;
       for(String word : words) {
           if(!s.startsWith(word,i)){
                return false;
           }
           i += word.length();
          if(s.length() == i) {
            return true; // best case for true if words length too big
          } 
       } 
         return false; 
    }
}