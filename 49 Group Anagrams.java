class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       
       Map<String, List<String>> ans = new HashMap<>();
       
       for(String str: strs) {
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        String sortedStr = new String(charArray);
        ans.putIfAbsent(sortedStr, new ArrayList<>());
        ans.get(sortedStr).add(str);
       }

       return new ArrayList<>(ans.values());
    }
}
