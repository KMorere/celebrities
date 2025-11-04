package def;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class Celebrities {
	private static LinkedHashMap<String, int[]> guests = new LinkedHashMap<String, int[]>();
	private static ArrayList<String> celebrities = new ArrayList<String>();
	private static ArrayList<String> nobody = new ArrayList<String>();
	
	public static void main(String[] args) {
		guests.put("Albert", new int[] {2, 5, 6});
		guests.put("Bénédicte", new int[] {3, 5, 6});
		guests.put("Christophe", new int[] {2, 4, 5, 6});
		guests.put("Delphine", new int[] {1, 2, 5, 6, 8});
		guests.put("Edouard", new int[] {6});
		guests.put("Françoise", new int[] {5});
		guests.put("Gaston", new int[] {2, 3, 5, 6, 8});
		guests.put("Heloïse", new int[] {2, 4, 5, 6, 7});
		
		String newCeleb = "";
		for (int i = 0; i < guests.size(); i++) {
			newCeleb = findCelebrity((i+1));
			
			if (newCeleb != "") {
				if (celebrities.contains(newCeleb)) {
					System.out.println(newCeleb);
				}
			}
		}
		
		if (celebrities.size() == 0)
			System.out.println("No one interesting at this party it seems...");
	}
	
	/**
	 * Search through every guest someone knows.
	 * If a guest that's known by everyone also knows other guests that are known the same
	 * Then they're a celebrity.
	 * @param key Current index of all guests.
	 * @return Return a name if they're a celebrity, else empty.
	 */
	private static String findCelebrity(int key) {
		String newCeleb = "";
		
		newCeleb = guests.keySet().toArray()[key-1].toString();
		
		if (isCelebrity(newCeleb)) {
			for (int i = 0; i < guests.get(newCeleb).length; i++) {
				if (nobody.contains(
						guests.keySet().toArray()
						[guests.get(newCeleb)[i]-1]
								.toString())
						)
					return "";
			}
			
			if (!celebrities.contains(newCeleb) && !nobody.contains(newCeleb)) 
				celebrities.add(newCeleb);
			return newCeleb;
		}
		
		return "";
	}
	
	/**
	 * Check if a guest is known by everyone else.
	 * @param _guest The current guest to check.
	 * @return Return true if they are known by everyone else.
	 */
	private static boolean isCelebrity(String _guest) {
		for (String guest : guests.keySet()) {
			int[] val = guests.get(guest);
			if (guest.equals(_guest)) {
				for (int i = 0; i < val.length; i++) {
					if (getCount(val[i]) < guests.size()-1 && !nobody.contains(_guest)) {
						nobody.add(_guest);
						return false;
					}
				}
			}
		}
		
		return true;
	}
	
	/**
	 * Returns how many times a guest is known.
	 * @param key The index from the Map.
	 * @return Return the amount of times a guest is known.
	 */
	private static int getCount(int key) {
		int index = 0;
		
		for (String guest : guests.keySet()) {
			int[] val = guests.get(guest);
			
			for (int i = 0; i < val.length; i++) {
				if (val[i] == (key)) {
					index++;
				}
			}
		}
		
		return index;
	}
}
