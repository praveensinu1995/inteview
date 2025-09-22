import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args) {
        List<List<String>> anagramGroups = groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat"));
        System.out.println(anagramGroups);
        for (List<String> anagrams : anagramGroups) {
            System.out.println(anagrams);
        }
    }

    /*
    OutPut:
      [
        [eat, tea, ate]
        [bat]
        [tan, nat]
      ]
     */
    public static List<List<String>> groupAnagrams(List<String> strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.size(); i++) {
            String s = strs.get(i);
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String str = new String(charArray);
            if (map.containsKey(str)) {
                map.get(str).add(strs.get(i));
            } else {
                List<String> list = new ArrayList<>();
                list.add(strs.get(i));
                map.put(str, list);
            }
        }
        result.addAll(map.values());
        return result;
    }


}