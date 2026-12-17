// ___________________________
//  - myFile : File 
//  - fileReader : Scanner
// _______________________________________
//  + getStringData(filename : String)  : ArrayList<String> 

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileOperator {
    private static File myFile;
    private static Scanner fileReader;

    public static ArrayList<String> getStringData(String filename) {
        ArrayList<String> list = new ArrayList<String>();

        try {
            myFile = new File(filename);
            fileReader = new Scanner(myFile);

            while (fileReader.hasNextLine()) {
                list.add(fileReader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}