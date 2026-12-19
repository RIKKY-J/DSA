
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int x = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            for (int j = 0; j < word.length(); j++) {
                if (x >= n) return false;

                if (s.charAt(x) != word.charAt(j)) {
                    return false;
                }

                x++;
            }

            if (x == n) return true;
        }

        return false;
    }
}
