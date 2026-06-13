package data_structure;

import java.util.*;

public class GroupAnagrams {

    public static List<List<String>>
    groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map =
                new HashMap<>();

        for(String word : strs) {

            char[] ch = word.toCharArray();

            Arrays.sort(ch);// a.e.t, a,n,t

            String sorted = new String(ch);

            map.putIfAbsent(   //If key does not exist, then insert it
                    sorted,
                    new ArrayList<>());

            map.get(sorted).add(word);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        String[] arr = {
                "eat","tea","tan",
                "ate","nat","bat"
        };

        System.out.println(groupAnagrams(arr));
    }
}