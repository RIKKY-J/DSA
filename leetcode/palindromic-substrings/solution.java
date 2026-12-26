class Solution {
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        for(int i =0; i< n; i++){

            for(int j =i; j< n; j++){
                if(isPalindrom(s, i, j)) count++;
            }
        }
        return count;
    }
    public boolean isPalindrom(String s , int x, int y){
        if(x == y) return true;
        while(x<y){
            if(s.charAt(x) == s.charAt(y)){
                x++;
                y--;
            }else return false;
        }
        return true;
    }
}