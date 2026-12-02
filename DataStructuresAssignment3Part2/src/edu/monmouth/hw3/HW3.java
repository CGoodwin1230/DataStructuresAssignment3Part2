package edu.monmouth.hw3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Scanner;

import edu.monmouth.owner.Owner;
import edu.monmouth.owner.OwnerException;
import edu.monmouth.vehicle.Boat;
import edu.monmouth.vehicle.BoatException;
import edu.monmouth.vehicle.Car;
import edu.monmouth.vehicle.CarException;
import edu.monmouth.vehicle.PowerTypes;
import edu.monmouth.vehicle.Vehicle;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class HW3 {

	public static void main(String[] args) {

		if(args.length != HW3Constants.REQUIRED_ARGS) {

			System.err.println(
					"Give properties file and data file");

			System.exit(
					HW3Constants.BAD_ARGS);
		}

		Properties properties =
				new Properties();

		try {

			FileInputStream input =
					new FileInputStream(args[0]);

			properties.load(input);

			properties.list(System.out);

			input.close();

		}
		catch(Exception e) {

			System.err.println(
					"Cannot open properties file");

			System.exit(
					HW3Constants.BAD_PROPERTIES);
		}

		String outputFile =
				properties.getProperty(
						"LogFileName");

		if(outputFile == null) {

			System.err.println(
					"Missing LogFileName property");

			System.exit(1);
		}

		try {

			PrintStream redirect =
					new PrintStream(outputFile);

			System.setOut(redirect);
			System.setErr(redirect);

		}
		catch(FileNotFoundException e) {

			System.exit(
					HW3Constants.BAD_REDIRECT);
		}

		String keyValueDelimiter =
				properties.getProperty(
						"KeyValueDelimiter");

		String valueDelimiter =
				properties.getProperty(
						"DelimiterBetweenOverAndVehicle");

		if(keyValueDelimiter == null
				|| valueDelimiter == null) {

			System.out.println(
					"Missing delimiter property");

			return;
		}

		try {

			Car car1 =
					new Car(
							PowerTypes.Gasoline,
							10);

			Car car2 =
					new Car(
							PowerTypes.Gasoline,
							10);

			Car car3 =
					new Car(
							PowerTypes.Diesel,
							10);

			System.out.println(
					car1.equals(car2));

			System.out.println(
					car1.hashCode());

			System.out.println(
					car2.hashCode());

			System.out.println(
					car1.equals(car3));

			System.out.println(
					car3.hashCode());

		}
		catch(CarException e) {

			System.out.println(
					e.getMessage());
		}

		HashMap<Owner, Vehicle> map =
				new HashMap<Owner, Vehicle>();

		try {

			Scanner input =
					new Scanner(
							new File(args[1]));

			while(input.hasNextLine()) {

				String line =
						input.nextLine();

				try {

					String[] pieces =
							line.split(
									keyValueDelimiter);

					if(pieces.length != 2) {
						throw new Exception();
					}

					String[] ownerData =
							pieces[0].split(
									valueDelimiter);

					String[] vehicleData =
							pieces[1].split(
									valueDelimiter);

					if(ownerData.length != 2) {
						throw new Exception();
					}

					Owner owner =
							new Owner(
									ownerData[0].trim(),
									Integer.parseInt(
											ownerData[1].trim()));

					Vehicle vehicle = null;

					PowerTypes power = null;

					if(vehicleData[1].trim().equalsIgnoreCase("GASOLINE")) {
						power = PowerTypes.Gasoline;
					}
					else if(vehicleData[1].trim().equalsIgnoreCase("DIESEL")) {
						power = PowerTypes.Diesel;
					}
					else if(vehicleData[1].trim().equalsIgnoreCase("FUELOIL")) {
						power = PowerTypes.FuelOil;
					}
					else if(vehicleData[1].trim().equalsIgnoreCase("ELECTRICITY")) {
						power = PowerTypes.Electricity;
					}
					else {
						throw new Exception();
					}

					if(vehicleData[0].trim().equalsIgnoreCase("c")) {

						vehicle =
								new Car(
										power,
										Integer.parseInt(
												vehicleData[2].trim()));
					}
					else if(vehicleData[0].trim().equalsIgnoreCase("b")) {

						vehicle =
								new Boat(
										power,
										Integer.parseInt(
												vehicleData[2].trim()));
					}
					else {
						throw new Exception();
					}

					map.put(owner, vehicle);

				}
				catch(Exception e) {

					System.out.println(
							"Invalid line discarded: "
									+ line);
				}
			}

			input.close();

		}
		catch(FileNotFoundException e) {

			System.out.println(
					"Cannot open data file");
		}

		System.out.println();
		System.out.println(
				"Number of mappings: "
						+ map.size());

		System.out.println();

		for(Map.Entry<Owner, Vehicle> entry
				: map.entrySet()) {

			System.out.println(
					entry.getKey());

			System.out.println(
					entry.getValue());

			System.out.println();
		}

		try {

			Owner existing =
					new Owner(
							"Alan Turing",
							1912);

			System.out.println(
					"Contains Alan Turing: "
							+ map.containsKey(
									existing));

			System.out.println(
					"Removed: "
							+ map.remove(
									existing));

		}
		catch(OwnerException e) {

			System.out.println(
					e.getMessage());
		}

		System.out.println();

		try {

			Owner missing =
					new Owner(
							"Nobody",
							2000);

			System.out.println(
					"Contains Nobody: "
							+ map.containsKey(
									missing));

			System.out.println(
					"Removed: "
							+ map.remove(
									missing));

		}
		catch(OwnerException e) {

			System.out.println(
					e.getMessage());
		}
		System.out.println();
		System.out.println("Assignment 3 - Part 2:");

		Deque<Owner> ownerStack =
		        new ArrayDeque<Owner>();

		for(Map.Entry<Owner, Vehicle> entry
		        : map.entrySet()) {

		    ownerStack.push(
		            entry.getKey());
		}

		try {

		    while(true) {

		        Owner owner =
		                ownerStack.pop();

		        System.out.println(
		                owner);
		    }
		}
		catch(NoSuchElementException e) {

		    System.out.println(
		            "All owners popped from stack");
		}
	}
}