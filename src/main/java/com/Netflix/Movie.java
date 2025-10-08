package com.Netflix;

public class Movie {
    private String movieTitle;
    private String genere;
    private double rating;

    public Movie(String movieTitle, String genere) {
        this.movieTitle = movieTitle;
        this.genere = genere;
    }

    public Movie(String movieTitle, String genere, double rating) {
        this.movieTitle = movieTitle;
        this.genere = genere;
        this.rating = rating;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getGenere() {
        return genere;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieTitle='" + movieTitle + '\'' +
                ", genere='" + genere + '\'' +
                ", rating=" + rating +
                '}';
    }


}
