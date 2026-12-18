import java.util.Scanner;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.HashMap;

/**
 * Advent of Code 2026 Day 2
 * Models a rover following a set of instructions
 * @author Neil Hemmerly
 **/

public class Rover{
	
	private static char currentWaypoint = 'r';
	private static String waypointOrder = "roygbv";
	private static HashMap<Character, Integer> charBuckets;


	public static void main(String[] args) {
		String filepath = args[0];
		Path path = FileSystems.getDefault().getPath(filepath);
		int distanceSum = 0;
		charBuckets = new HashMap<>();
		try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
			int charcode;
			while((charcode = reader.read()) != -1) {
				char c = (char) charcode;
				if (!waypointOrder.contains(Character.toString(c))) {
					continue;
				}
				int distance = nextDistance(c);
				sortWaypoints(c);
				distanceSum += distance;
				currentWaypoint = c;
			}
		} catch (IOException e) {
			System.out.printf("Could not read file: %s\n", path.toString());
			e.printStackTrace();
		}

		System.out.printf("Total distance: %d\n", distanceSum);
		currentWaypoint = 'r';
		System.out.printf("Sorted Distance: %d\n", sortedDistance());
	}

	public static int nextDistance(char waypoint) {
		int currIndex = waypointOrder.indexOf(currentWaypoint);
		int nextIndex = waypointOrder.indexOf(waypoint);
		int directDistance = nextIndex - currIndex;
		if (directDistance > 0) {
			return directDistance;
		} else if (directDistance < 0) {
			return (waypointOrder.length() + directDistance);
		}
		return waypointOrder.length();
	}

	public static void sortWaypoints(char newChar){
		if (!charBuckets.containsKey(newChar)) {
			charBuckets.put(newChar, 1);
			return;
		}
		charBuckets.put(newChar, charBuckets.get(newChar) + 1);
	}

	public static int sortedDistance() {
		int sum = 0;
		for (String c : waypointOrder.split("")) {
			System.out.println(c);
			Integer curr = charBuckets.get(c.charAt(0));
			if (curr != null) {
				int val = curr;
			} else {
				continue;
			}
			sum += nextDistance(c.charAt(0)) * charBuckets.get(c.charAt(0));
		}
		return sum;
	}
}
