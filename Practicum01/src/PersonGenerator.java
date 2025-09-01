import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class PersonGenerator {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> CSVPersons = new ArrayList<>();

        /*
         * ID (a String)
         * FirstName
         * LastName
         * Title (a string like Mr., Mrs., Ms., Dr., etc.)
         * YearOfBirth (an int)
         */

        String ID = "";
        String firstName = "";
        String lastName = "";
        String title = "";
        int yearOfBirth = 0;
        String CSVPersonRec = "";

        boolean done = false;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter ID");
            firstName = SafeInput.getNonZeroLenString(in, "Enter your first name");
            lastName = SafeInput.getNonZeroLenString(in, "Enter your last name");
            title = SafeInput.getNonZeroLenString(in, "Enter your title");
            yearOfBirth = SafeInput.getRangedInt(in, "Enter your year of birth", 1000, 9999);

            CSVPersonRec = ID + ", " + firstName + ", " + lastName + ", " + title + ", " + yearOfBirth;
            CSVPersons.add(CSVPersonRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\PersonTestData.txt");

        try {
            // Java pattern of inherited classes
            // Wrap BufferedWriter around lower level BufferedOutputStream
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            // Write a file

            for (String rec : CSVPersons) {
                writer.write(rec, 0, rec.length());
                writer.newLine();  // adds the new line
            }

            writer.close(); // must close the file to seal it and flush buffer
            System.out.println("Data file written!");
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}