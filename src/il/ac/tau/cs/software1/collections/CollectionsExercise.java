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
- @pre: mapsList != null && mapsList.size() > 0
- @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character,Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character key = entry.getKey();
				Set<String> strings = entry.getValue();

				result.putIfAbsent(key, 0);
				counts.putIfAbsent(key, new HashMap<>());

				Map<String, Integer> strMap = counts.get(key);
				for (String s : strings) {
					int newCount = strMap.getOrDefault(s, 0) + 1;
					strMap.put(s, newCount);
					if (newCount > result.get(key)) {
						result.put(key, newCount);
					}
				}
			}
		}
		return result;
	}

	/*
- @pre: p is a prime number
- @pre: the numbers in lst are not negative
- @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				double cosA = Math.cos(a % p);
				double cosB = Math.cos(b % p);
				return Double.compare(cosA, cosB);
			}
		});
		return copy;
	}
}
