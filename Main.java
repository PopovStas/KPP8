package lab8;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Flight> flights = Arrays.asList(
                new Flight(1, "Kyiv", 750),
                new Flight(2, "Warsaw", 450),
                new Flight(3, "London", 2400),
                new Flight(4, "Odessa", 480),
                new Flight(5, "Paris", 2100)
        );

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("flights.txt"))) {
            for (Flight f : flights) {
                bw.write(f.toString());
                bw.newLine();
            }
            System.out.println("Файл flights.txt успішно записано");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл: " + e.getMessage());
        }

        try (BufferedReader br = new BufferedReader(new FileReader("flights.txt"))) {
            System.out.println("\nЧИТАННЯ ФАЙЛУ (IO)");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }

        try {
            System.out.println("\nЧИТАННЯ ФАЙЛУ (NIO)");
            Path path = Path.of("flights.txt");
            List<String> lines = Files.readAllLines(path);
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Помилка NIO: " + e.getMessage());
        }

        try {
            validateFlight(new Flight(6, "InvalidCity", -100));
        } catch (InvalidFlightException e) {
            System.out.println("Власне виключення: " + e.getMessage());
        }

        try {
            int[] arr = new int[2];
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Помилка: вихід за межі масиву");
        }
    }

    public static void validateFlight(Flight flight) throws InvalidFlightException {
        if (flight.getDistance() < 0) {
            throw new InvalidFlightException("Відстань не може бути від’ємною: " + flight.getDistance());
        }
    }
}
