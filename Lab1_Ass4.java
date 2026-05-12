import java.util.Scanner;

public class MovieSorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] movies = new String[10];
        float[] ratings = new float[10];
        int count = 0;

        System.out.println("Enter movie details (type 'done' to stop):");

        while (count < 10) {
            System.out.print("Enter movie name: ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("done")) {
                break;
            }
            System.out.print("Enter rating (1.0 - 10.0): ");
            float rating = sc.nextFloat();
            sc.nextLine();
            movies[count] = name;
            ratings[count] = rating;
            count++;
        }

        if (count < 5) {
            System.out.println("Please enter at least 5 movies.");
            return;
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (ratings[j] < ratings[j + 1]) {
                    float tempRating = ratings[j];
                    ratings[j] = ratings[j + 1];
                    ratings[j + 1] = tempRating;

                    String tempMovie = movies[j];
                    movies[j] = movies[j + 1];
                    movies[j + 1] = tempMovie;
                }
            }
        }

        System.out.println("\nMovies sorted by rating (descending):");
        for (int i = 0; i < count; i++) {
            System.out.println(movies[i] + " - Rating: " + ratings[i]);
        }
    }
}
