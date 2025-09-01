import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> CSVProducts = new ArrayList<>();

        /*
         * ID (a String)
         * Name
         * Description
         * Cost
         */

        String ID = "";
        String name = "";
        String description = "";
        double cost = 0;
        String CSVProductRec = "";

        boolean done = false;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter ID");
            name = SafeInput.getNonZeroLenString(in, "Enter the product name");
            description = SafeInput.getNonZeroLenString(in, "Enter the product description");
            cost = SafeInput.getDouble(in, "Enter the product cost");

            CSVProductRec = ID + ", " + name + ", " + description + ", " + cost;
            CSVProducts.add(CSVProductRec);

            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\ProductTestData.txt");

        try {
            // Typical java pattern of inherited classes
            // we wrap a BufferedWriter around a lower level BufferedOutputStream
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            // Finally can write the file LOL!

            for (String rec : CSVProducts) {
                writer.write(rec, 0, rec.length());  // stupid syntax for write rec
                // 0 is where to start (1st char) the write
                // rec.length() is how many chars to write (all)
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