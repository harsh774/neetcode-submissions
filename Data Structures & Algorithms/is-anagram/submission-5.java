class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(map.get(ch), 0) + 1);
        }
        for (char ch : t.toCharArray()) {
            map2.put(ch, map2.getOrDefault(map2.get(ch), 0) + 1);
        }

        for (char ch : s.toCharArray()) {
            if (!map.containsKey(ch) || !map2.containsKey(ch)) {
                return false;
            }
            int countInMap = map.get(ch);
            int countInMap2 = map2.get(ch);

            if (countInMap != countInMap2)
                return false;
        }

        for (char ch : t.toCharArray()) {
            if (!map.containsKey(ch) || !map2.containsKey(ch)) {
                return false;
            }
            int countInMap = map.get(ch);
            int countInMap2 = map2.get(ch);

            if (countInMap != countInMap2)
                return false;
        }

        return true;
    }
}
