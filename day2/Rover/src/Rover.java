import java.util.Scanner;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

/**
 * Advent of Code 2026 Day 2
 * Models a rover following a set of instructions
 * @author Neil Hemmerly
 **/

public class Rover{
	
	private char currentWaypoint = 'r';
	private String waypointOrder = "roygbiv";

	public static void main(String[] args) {
		String filepath = args[0];
		Path path = FileSystems.getDefault().getPath(filepath);
		try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
			int charcode;
			while((charcode = reader.read()) != -1) {
				char c = (char) charcode;
				System.out.print(c);
			}
		} catch (IOException e) {
			System.out.printf("Could not read file: %s\n", path.toString());
			e.printStackTrace();
		}

		
	}

	public int nextDistance(char waypoint) {
		
	}
}
