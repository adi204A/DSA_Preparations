class Solution {
    public boolean makeSubStr(String newStr, String subStr, HashMap<Character,Set<Character>> map){
        if(newStr.equals(subStr)){
            return true;
        }
        for(int i = 0; i < subStr.length(); i++){
            char ch = subStr.charAt(i);
            char target = newStr.charAt(i);
            if(ch == target){
                continue;
            }
            if(!map.containsKey(ch)){
                return false;
            }
            if(!map.get(ch).contains(target)){
                return false;
            }
        }
        return true;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int len = sub.length();
        HashMap<Character,Set<Character>> map = new HashMap<>();
        for(int i = 0; i < mappings.length; i++){
            if(map.containsKey(mappings[i][0])){
                Set<Character> set = map.get(mappings[i][0]);
                set.add(mappings[i][1]);
                map.put(mappings[i][0],set);
            }else{
                Set<Character> set = new HashSet<>();
                set.add(mappings[i][1]);
                map.put(mappings[i][0],set);
            }
        }
        for(int i = 0; i <= s.length()-len; i++){
            String newStr = s.substring(i, i+len);
            boolean isSubStr = makeSubStr(newStr, sub, map);
            if(isSubStr){
                return true;
            }
        }
        return false;
    }
}