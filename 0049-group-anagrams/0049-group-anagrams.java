
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        LinkedHashMap<String, ArrayList<String>> map =
            new LinkedHashMap<>();

        // Traverse every word
        for (int i = 0; i < strs.length; i++) {

            String word = strs[i];

            char[] chars = word.toCharArray();

            Arrays.sort(chars);

            String key = new String(chars);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}
