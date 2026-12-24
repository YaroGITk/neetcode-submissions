class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> dict = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            dict.putIfAbsent(key, new ArrayList<>());
            dict.get(key).add(str);
        }

        return new ArrayList<>(dict.values());
    }
}
