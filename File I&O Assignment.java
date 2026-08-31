import java.io.*;
import java.util.*;

class WordFrequency {
    public static void main(String[] args) {

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        HashMap<String, Integer> wordCount = new HashMap<>();

        try {
            // Read from input file
            BufferedReader reader = new BufferedReader(
                    new FileReader(inputFile));

            String line;

            while ((line = reader.readLine()) != null) {

                // Convert to lowercase and remove punctuation
                line = line.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "");

                // Split line into words
                String[] words = line.split("\\s+");

                // Count word frequency
                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                    }
                }
            }

            reader.close();

            // Write result to output file
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(outputFile));

            writer.write("Word Frequency:\n");
            writer.write("----------------\n");

            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
                writer.write(entry.getKey() + " : " + entry.getValue());
                writer.newLine();
            }

            writer.close();

            System.out.println("Word frequency counted successfully.");
            System.out.println("Result written to " + outputFile);

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
