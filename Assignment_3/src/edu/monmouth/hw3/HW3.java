package edu.monmouth.hw3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Scanner;
import java.util.Set;
import edu.monmouth.owner.Owner;
import edu.monmouth.owner.OwnerException;
import edu.monmouth.vehicle.*;

public class HW3 {

	private static String keyValueDelimiter;
	private static String fieldDelimiter;

	public static void main(String[] args) {

		init(args);

		System.out.println("\n---- Verifying equals() and hashCode() are consistent ----");
		verifyVehicles();

		Map<Owner, Vehicle> owners = new HashMap<>();

		System.out.println("\n---- Reading " + args[HW3Constants.DATAFILEARG] + " ----");
		readDataFile(args[HW3Constants.DATAFILEARG], owners);

		System.out.println("\n---- Number of key-value pairs ----");
		System.out.println(owners.size());

		System.out.println("\n---- All keys and values ----");
		printMap(owners);

		System.out.println("\n---- Owner that IS in the HashMap ----");

		try {
			Owner knownOwner = new Owner("Alan Turing", 1912);
			System.out.println("Owner - " + knownOwner);
			System.out.println("containsKey() returned: " + owners.containsKey(knownOwner));
			System.out.println("remove() returned: " + owners.remove(knownOwner));
		}

		catch (OwnerException oe) {
			System.err.println(oe.getMessage());
			oe.printStackTrace();
		}

		System.out.println("\n---- All keys and values after the remove ----");
		printMap(owners);

		System.out.println("\n---- Owner that IS NOT in the HashMap ----");

		try {
			Owner unknownOwner = new Owner("Linus Torvalds", 1969);
			System.out.println("Owner - " + unknownOwner);
			System.out.println("containsKey() returned: " + owners.containsKey(unknownOwner));
			System.out.println("remove() returned: " + owners.remove(unknownOwner));
		}

		catch (OwnerException oe) {
			System.err.println(oe.getMessage());
			oe.printStackTrace();
		}

		// Part 2 - HashSet populated with the keys of the HashMap
		Set<Owner> ownerSet = new HashSet<>(owners.keySet());

		System.out.println("\n---- All keys in the HashSet ----");
		printSet(ownerSet);

		System.out.println("\n---- Owner that IS in the HashSet ----");

		try {
			Owner knownOwner = new Owner("Grace Hopper", 1906);
			System.out.println("Owner - " + knownOwner);
			System.out.println("contains() returned: " + ownerSet.contains(knownOwner));
			System.out.println("remove() returned: " + ownerSet.remove(knownOwner));
		}

		catch (OwnerException oe) {
			System.err.println(oe.getMessage());
			oe.printStackTrace();
		}

		System.out.println("\n---- All keys in the HashSet after the remove ----");
		printSet(ownerSet);

		System.out.println("\n---- Owner that IS NOT in the HashSet ----");

		try {
			Owner unknownOwner = new Owner("Linus Torvalds", 1969);
			System.out.println("Owner - " + unknownOwner);
			System.out.println("contains() returned: " + ownerSet.contains(unknownOwner));
			System.out.println("remove() returned: " + ownerSet.remove(unknownOwner));
		}

		catch (OwnerException oe) {
			System.err.println(oe.getMessage());
			oe.printStackTrace();
		}

		System.out.println("\n---- All keys in the HashSet (unchanged) ----");
		printSet(ownerSet);

	}


	public static void init(String[] args) {
		if (args.length != HW3Constants.REQUIREDARGS) {
			System.err.println("Please enter your properties file and your data file.");
			System.exit(HW3Constants.BADARGS);
		}

		Properties props = new Properties();

		try (FileInputStream fis = new FileInputStream(args[HW3Constants.PROPERTIESFILEARG])) {
			props.load(fis);
			props.list(System.out);
		}

		catch (IOException ioe) {
			System.err.println("Error loading properties file: " + ioe.getMessage());
			ioe.printStackTrace();
			System.exit(HW3Constants.BADPROPERTIESFILE);
		}

		String redirectFile = getProperty(props, HW3Constants.LOGFILEPROPERTY);

		try {
			PrintStream redirectStream = new PrintStream(redirectFile);
			System.setOut(redirectStream);
			System.setErr(redirectStream);
		}

		catch (FileNotFoundException fe) {
			System.err.println("Cannot redirect stderr and stdout " + fe.getMessage());
			fe.printStackTrace();
			System.exit(HW3Constants.BADREDIRECT);
		}

		props.list(System.out);

		keyValueDelimiter = getProperty(props, HW3Constants.KEYVALUEDELIMITERPROPERTY);
		fieldDelimiter = getProperty(props, HW3Constants.FIELDDELIMITERPROPERTY);
	}

	public static String getProperty(Properties props, String propertyName) {
		String value = props.getProperty(propertyName);

		if (value == null || value.isEmpty()) {
			System.err.println("Missing required property: " + propertyName);
			System.exit(HW3Constants.MISSINGPROPERTY);
		}

		return value;
	}

	public static void verifyVehicles() {

		try {
			checkConsistent(new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.GASOLINE, 4), new Car(PowerTypes.DEISEL, 60));
		}

		catch (CarException ce) {
			System.err.println(ce.getMessage());
			ce.printStackTrace();
		}

		try {
			checkConsistent(new Boat(PowerTypes.FUELOIL, 100), new Boat(PowerTypes.FUELOIL, 100), new Boat(PowerTypes.ELECTRICITY, 42));
		}

		catch (BoatException be) {
			System.err.println(be.getMessage());
			be.printStackTrace();
		}

		try {
			checkConsistent(new Bus(PowerTypes.DEISEL, 300), new Bus(PowerTypes.DEISEL, 300), new Bus(PowerTypes.GASOLINE, 500));
		}

		catch (BusException be) {
			System.err.println(be.getMessage());
			be.printStackTrace();
		}
	}

	public static void checkConsistent(Vehicle first, Vehicle same, Vehicle different) {

		System.out.println("Equivalent:   " + first + " (hashCode " + first.hashCode() + ") and " + same + " (hashCode " + same.hashCode() + ")");
		System.out.println("  equals() returned: " + first.equals(same));
		System.out.println("  same hashCode: " + (first.hashCode() == same.hashCode()));

		System.out.println("Inequivalent: " + first + " (hashCode " + first.hashCode() + ") and " + different + " (hashCode " + different.hashCode() + ")");
		System.out.println("  equals() returned: " + first.equals(different));
		System.out.println("  same hashCode: " + (first.hashCode() == different.hashCode()));

		boolean consistent = first.equals(same) && first.hashCode() == same.hashCode()
				&& !first.equals(different) && first.hashCode() != different.hashCode();

		System.out.println("  " + first.getClass().getSimpleName() + (consistent ? " is consistent" : " is NOT consistent"));
	}

	public static void readDataFile(String dataFile, Map<Owner, Vehicle> owners) {

		try (Scanner sc = new Scanner(new File(dataFile))) {
			int lineNumber = 1;
			while (sc.hasNextLine()) {
				String line = sc.nextLine();

				String[] parts = line.split(keyValueDelimiter, HW3Constants.KEEPEMPTYFIELDS);

				if (parts.length != HW3Constants.REQUIREDPARTS) {
					System.err.println("Line " + lineNumber + " - Invalid line, expected an Owner and a Vehicle");
				}

				else {
					Owner owner = createOwner(parts[HW3Constants.OWNERPART], lineNumber);
					Vehicle vehicle = createVehicle(parts[HW3Constants.VEHICLEPART], lineNumber);

					if (owner != null && vehicle != null) {
						owners.put(owner, vehicle);
					}
				}
				lineNumber++;
			}
		}

		catch (FileNotFoundException fe) {
			System.err.println("Your data file " + dataFile + " was not found");
			fe.printStackTrace();
			System.exit(HW3Constants.BADDATAFILE);
		}
	}

	public static Owner createOwner(String ownerData, int lineNumber) {
		String[] fields = ownerData.split(fieldDelimiter, HW3Constants.KEEPEMPTYFIELDS);

		if (fields.length != HW3Constants.OWNERFIELDS) {
			System.err.println("Line " + lineNumber + " - Invalid Owner");
			return null;
		}

		try {
			int yearOfBirth = Integer.parseInt(fields[HW3Constants.YEARFIELD]);
			return new Owner(fields[HW3Constants.NAMEFIELD], yearOfBirth);
		}

		catch (NumberFormatException ne) {
			System.err.println("Line " + lineNumber + " - Invalid owner information");
		}

		catch (OwnerException oe) {
			System.err.println("Line " + lineNumber + " - " + oe.getMessage());
			oe.printStackTrace();
		}

		return null;
	}

	public static Vehicle createVehicle(String vehicleData, int lineNumber) {
		String[] fields = vehicleData.split(fieldDelimiter, HW3Constants.KEEPEMPTYFIELDS);

		if (fields.length != HW3Constants.VEHICLEFIELDS) {
			System.err.println("Line " + lineNumber + " - Invalid Vehicle");
			return null;
		}

		String vehicle = fields[HW3Constants.TYPEFIELD];
		String powerType = fields[HW3Constants.POWERFIELD];

		switch (vehicle) {

			case HW3Constants.CARTYPE:

				try {
					int engineSize = Integer.parseInt(fields[HW3Constants.SIZEFIELD]);
					return new Car(PowerTypes.valueOf(powerType), engineSize);
				}

				catch (IllegalArgumentException ie) {
					System.err.println("Line " + lineNumber + " - Invalid car information");
				}

				catch (CarException ce) {
					System.err.println("Line " + lineNumber + " - " + ce.getMessage());
					ce.printStackTrace();
				}

				break;

			case HW3Constants.BOATTYPE:

				try {
					int boatLength = Integer.parseInt(fields[HW3Constants.SIZEFIELD]);
					return new Boat(PowerTypes.valueOf(powerType), boatLength);
				}

				catch (IllegalArgumentException ie) {
					System.err.println("Line " + lineNumber + " - Invalid boat information");
				}

				catch (BoatException be) {
					System.err.println("Line " + lineNumber + " - " + be.getMessage());
					be.printStackTrace();
				}

				break;

			default:
				System.err.println("Line " + lineNumber + " - Invalid vehicle type");
		}

		return null;
	}

	public static void printMap(Map<Owner, Vehicle> owners) {
		for (Map.Entry<Owner, Vehicle> entry : owners.entrySet()) {
			System.out.println("Key: " + entry.getKey() + " - Value: " + entry.getValue());
		}
	}

	public static void printSet(Set<Owner> ownerSet) {
		Iterator<Owner> iterator = ownerSet.iterator();

		while (iterator.hasNext()) {
			System.out.println("Key: " + iterator.next());
		}
	}
}
