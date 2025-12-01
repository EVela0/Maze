import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            File dataFile = new File("/workspaces/Maze/maze.dat");
            System.out.println("Reading: " + dataFile.getAbsolutePath());

            Scanner file = new Scanner(dataFile);

            while (file.hasNextLine()) {
                Maze m = new Maze(file);  
                System.out.println(m);

                if (file.hasNextLine())
                    file.nextLine();
            }

            file.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
