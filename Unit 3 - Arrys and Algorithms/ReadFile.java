package MarketFolder;

import java.io.*;
import java.util.*;

public class ReadFile {
    // Use ArrayLists instead of fixed arrays
    ArrayList<String> students = new ArrayList<>();
    ArrayList<Integer> days = new ArrayList<>();

    public ReadFile(String fname) throws FileNotFoundException {
        File f = new File(fname);
        Scanner input = new Scanner(f);

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.isEmpty()) continue; // Skips blank lines at the end of the file

            int space = line.indexOf(" ");
            students.add(line.substring(0, space));
            days.add(Integer.parseInt(line.substring(space + 1)));
        }
        input.close();
    }

    public static void main(String[] args) {
        try {
            ReadFile r = new ReadFile("names.txt");
            System.out.println("Loaded: " + r.students);
        } catch (FileNotFoundException e) {
            // Always print the error so you know if the file wasn't found!
            System.out.println("Could not find names.txt");
            e.printStackTrace();
        }
    }
}