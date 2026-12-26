class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> st = new HashSet<>();
        for(int i=0; i< bulbs.size(); i++){
            int temp = bulbs.get(i);
            if(st.contains(temp)){
                st.remove(temp);
            }else st.add(temp);
            
        }
        List<Integer> ans = new ArrayList<>();
        for(int x : st){
            ans.add(x);
        }
        Collections.sort(ans);
        return ans;
    }
}