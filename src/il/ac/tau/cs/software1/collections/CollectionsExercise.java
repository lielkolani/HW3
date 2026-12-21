package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
    Map<Character, Map<String, Integer>> counts = new HashMap<>();

    for (Map<Character, Set<String>> map : mapsList) {
        for (Character c : map.keySet()) {
            if (!counts.containsKey(c)) {
                counts.put(c, new HashMap<>());
            }
            Map<String, Integer> stringCounts = counts.get(c);

            for (String s : map.get(c)) {
                if (!stringCounts.containsKey(s)) {
                    stringCounts.put(s, 1);
                } else {
                    stringCounts.put(s, stringCounts.get(s) + 1);
                }
            }
        }
    }

    Map<Character, Integer> result = new HashMap<>();
    for (Character c : counts.keySet()) {
        Map<String, Integer> stringCounts = counts.get(c);

        int max = 0;
        for (Integer count : stringCounts.values()) {
            if (count > max) {
                max = count;
            }
        }
        result.put(c, max);
    }

    return result;
}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
    public static int weirdCompare(int a, int b, int p) {
        if (Math.cos(a % p) < Math.cos(b % p)) {
            return -1;
        } else if (Math.cos(b % p) < Math.cos(a % p)) {
            return 1;
        }
        return 0;
    }

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
	List<Integer> result = new ArrayList<>(lst);

    Collections.sort(result, new Comparator<Integer>() {
        @Override
        public int compare(Integer a, Integer b) {
            return weirdCompare(a, b, p);
        }
    });
    
    return result;
    }
}
