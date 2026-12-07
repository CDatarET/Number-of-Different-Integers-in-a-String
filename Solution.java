class Solution {
    public int numDifferentIntegers(String word) {
        String[] strs = word.split("[qwertyuiopasdfghjklzxcvbnm]");
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            if(strs[i] == ""){
                continue;
            }

            int j = 0;
            while(j < strs[i].length() && strs[i].charAt(j) == '0'){
                j++;
            }

            map.put(strs[i].substring(j), 1);
        }

        return map.size();
    }
}
