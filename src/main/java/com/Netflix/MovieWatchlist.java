package com.Netflix;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MovieWatchlist {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Movie> movieWatchList = myWatchList();
        Movie movie;
//        HashMap<String, Double> ratings = new HashMap<>();

        boolean running = true;

        System.out.println("🎬 Welcome to your Movie Watchlist!");

        while (running) {
            mainMenu();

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
                    String movieTitle = scanner.nextLine().trim();
                    if (movieTitle.isEmpty()) {
                        System.out.println("Movie title cannot be empty.");
                    } else {
                        System.out.println("What is the genre?");
                        String genre = scanner.nextLine();
                        System.out.println("how much would you rate it?");
                        double rating = scanner.nextDouble();
                        movie = new Movie(movieTitle,genre,rating);
                        movieWatchList.add(movie);
                        writeToWatchlistTxt(movie);
                        System.out.println(movieTitle + " added to your watchlist!");
                    }
                    break;

                case 2:
                    if (movieWatchList.isEmpty()) {
                        System.out.println("Your watchlist is empty. Add some movies first!");
                    } else {
                        System.out.println("\n🎞️ Your Watchlist:");
                        System.out.println("   Title                Genre       Rating");
                        int index = 1;
                        for (Movie movieList : movieWatchList) {
                            System.out.printf("%-20s %-15s %-5.1f%n",
                                    movieList.getMovieTitle(),
                                    movieList.getGenere(),
                                    movieList.getRating());
                        }
                        System.out.println("Total movies: " + movieWatchList.size());
                    }
//                    readFromWatchlistTxt();
                    break;

                case 3:
//                    if (movieWatchList.isEmpty()) {
//                        System.out.println("No movies available to rate. Add one first!");
//                        break;
//                    }
//                    System.out.print("Enter movie to rate: ");
//                    String rateMovie = scanner.nextLine();
//                    if (movieWatchList.contains(rateMovie)) {
//                        System.out.print("Enter rating (0-10): ");
//                        if (scanner.hasNextDouble()) {
//                            double rate = scanner.nextDouble();
//                            scanner.nextLine();
//                            ratings.put(rateMovie, rate);
//                            System.out.println(rateMovie + " rated " + rate + "⭐!");
//                        } else {
//                            System.out.println("Invalid rating input.");
//                            scanner.nextLine(); // clear invalid input
//                        }
//                    } else {
//                        System.out.println("Movie not found in your watchlist.");
//                    }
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

    public static void mainMenu(){
        System.out.println("\nMenu:");
        System.out.println("1. Add a movie");
        System.out.println("2. View your watchlist");
        System.out.println("3. Update a movie list");
        System.out.println("4. Exit");
        System.out.print("> ");
    }

    public static void writeToWatchlistTxt (Movie movie){
        try {
            FileWriter writer = new FileWriter("src/main/resources/Watchlist.csv",true); // This will create or overwrite the file
            writer.append(String.format("%s,%s,%.1f%n", movie.getMovieTitle(), movie.getGenere(), movie.getRating()));
            System.out.println("Cat names have been written to cats.txt");
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    public static ArrayList<Movie> myWatchList(){
        ArrayList<Movie> movieList = new ArrayList<>();
        readFromWatchlistTxt(movieList);
        return movieList;
    }

    public static void readFromWatchlistTxt(ArrayList<Movie> movieList){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/Watchlist.csv"));
            String line;
            reader.readLine();//skip the first line
            while ((line= reader.readLine())!=null){
                String[] parts = line.split(",");
                String title = parts[0];
                String genre = parts[1];
                double rating = Double.parseDouble(parts[2]);
                movieList.add(new Movie(title,genre,rating));
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
