package com.Netflix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MovieWatchlist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> watchlist = new ArrayList<>();
        HashMap<String, Double> ratings = new HashMap<>();

        boolean running = true;

        System.out.println("🎬 Welcome to your Movie Watchlist!");

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Add a movie");
            System.out.println("2. View your watchlist");
            System.out.println("3. Rate a movie");
            System.out.println("4. Exit");
            System.out.print("> ");

            // Make sure user input is valid
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear ENTER

            switch (choice) {
                case 1:
                    System.out.print("Enter movie title: ");
                    String movie = scanner.nextLine().trim();
                    if (movie.isEmpty()) {
                        System.out.println("Movie title cannot be empty.");
                    } else {
                        watchlist.add(movie);
                        System.out.println(movie + " added to your watchlist!");
                    }
                    break;

                case 2:
                    if (watchlist.isEmpty()) {
                        System.out.println("Your watchlist is empty. Add some movies first!");
                    } else {
                        System.out.println("\n🎞️ Your Watchlist:");
                        for (String m : watchlist) {
                            String rating = ratings.containsKey(m)
                                    ? "⭐ " + ratings.get(m)
                                    : "Not rated yet";
                            System.out.println("- " + m + " (" + rating + ")");
                        }
                        System.out.println("Total movies: " + watchlist.size());
                    }
                    break;

                case 3:
                    if (watchlist.isEmpty()) {
                        System.out.println("No movies available to rate. Add one first!");
                        break;
                    }
                    System.out.print("Enter movie to rate: ");
                    String rateMovie = scanner.nextLine();
                    if (watchlist.contains(rateMovie)) {
                        System.out.print("Enter rating (0-10): ");
                        if (scanner.hasNextDouble()) {
                            double rate = scanner.nextDouble();
                            scanner.nextLine();
                            ratings.put(rateMovie, rate);
                            System.out.println(rateMovie + " rated " + rate + "⭐!");
                        } else {
                            System.out.println("Invalid rating input.");
                            scanner.nextLine(); // clear invalid input
                        }
                    } else {
                        System.out.println("Movie not found in your watchlist.");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("👋 Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
