class Solution {
    public boolean isAnagram(String s, String t) {
        boolean isAnagram = false;
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Integer> sMap = getStringMap(s);
        HashMap<Character, Integer> tMap = getStringMap(t);
        if(sMap.equals(tMap)){
            return true;
        }
        return isAnagram;

    }
    public HashMap<Character, Integer> getStringMap(String textToMap){
        HashMap<Character, Integer> sMap = new HashMap<>();
        for(int i = 0; i < textToMap.length(); i++){
            char temp = textToMap.charAt(i);
            if(sMap.containsKey(temp)){
                sMap.put(temp, sMap.get(temp)+1);
            }
            else {
                sMap.put(temp, 1);
            }
        }
        return sMap;
    }
}
