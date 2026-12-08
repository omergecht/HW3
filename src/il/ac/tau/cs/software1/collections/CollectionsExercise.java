package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> wordsInEachLetter = new HashMap<>(); // a map from each letter to a map of words associated with that letter and their counts
		for (Map<Character, Set<String>> map : mapsList) { // checking all the maps 
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) { // getting the letter and the set of words associated with it
				Character letter = entry.getKey();
				Set<String> words = entry.getValue();
				Map<String, Integer> wordCounts = wordsInEachLetter.getOrDefault(letter, new HashMap<>()); // get the map of words associated with this letter, or create a new one if it doesn't exist
				for (String word : words) {
					wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1); // counting how many times each word appears for each letter
				}
				wordsInEachLetter.put(letter, wordCounts);
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : wordsInEachLetter.entrySet()) { // for each letter, find the maximum times a word was associated with it
			Character letter = entry.getKey();
			Map<String, Integer> wordCounts = entry.getValue();
			int max = 0;
			for (int wordCount : wordCounts.values()) {
				if (wordCount > max) {
					max = wordCount;
				}
			}
			result.put(letter, max);
		}
		return result; // returning a map from each letter to the maximum number of times a word was associated with it
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst); // create a copy of the list to sort
		Collections.sort(sortedList, new ComparatorCos(p)); // sort the list using the ComparatorCos class that compares the cos of the numbers modulo p
		return sortedList; // return the sorted list
	}

	public static class ComparatorCos implements java.util.Comparator<Integer> {
		private int p;

		public ComparatorCos(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) { // compare the cos of a and b modulo p
			double cosA = Math.cos(a % p);
			double cosB = Math.cos(b % p);
			return Double.compare(cosA, cosB);
		}
	}
}
