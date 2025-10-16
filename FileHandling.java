import java.io.*;

public class FileHandling {
    public static void main(String[] args) {
        try {
            // Create and write to the file
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, this is a file handling example in Java.\n");
            writer.write("We are writing and then reading from sample.txt.");
            writer.close();
            System.out.println("File written successfully.");

            // Read from the file
            FileReader reader = new FileReader("sample.txt");
            BufferedReader br = new BufferedReader(reader);
            String line;
            System.out.println("\nContents of sample.txt:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } 
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
