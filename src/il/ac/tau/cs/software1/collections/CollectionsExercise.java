package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;


public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character,Map<String,Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList){
			for (Character c : dict.keySet()){
				if (counts.containsKey(c) == false){
					counts.put(c, new HashMap<>());
				}
				Map<String,Integer> inner = counts.get(c);
				for (String s : dict.get(c)){
					inner.put(s, inner.getOrDefault(s,0) + 1);
				}
			}
		}

		Map<Character,Integer> res = new HashMap<>();
		for (Character c : counts.keySet()){
			int max = 0;
			for (Integer n : counts.get(c).values()){
				if (n>max){
					max = n;
				}
			}
			res.put(c,max);
		}

		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> res = new ArrayList<>(lst);
		Collections.sort(res, (a,b) -> Double.compare(Math.cos(a%p), Math.cos(b%p)));
		return res;
	}
}
