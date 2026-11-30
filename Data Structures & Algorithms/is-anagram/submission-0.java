class Solution {
    public boolean isAnagram(String s, String t) 
    {
       int n = s.length();
       int m = t.length();

       char[] j = s.toCharArray();
       char[] k = t.toCharArray();

       Arrays.sort(j);
       Arrays.sort(k);

       
            return Arrays.equals(j,k);
        
       

      
    }
}
