import java.util.*;

public class Maze {

    private char[][] grid;     // holds the maze letters
    private boolean solvable;  // true if S can reach E

    // read 20 lines from the file and store them
    public Maze(Scanner file) {
        grid = new char[20][20];

        for (int r = 0; r < 20; r++) {
            String line = file.nextLine();   // get the row
            for (int c = 0; c < 20; c++) {
                grid[r][c] = line.charAt(c); // put chars into array
            }
        }

        solvable = solve(); // check if the maze works
    }

    // find S and run DFS
    private boolean solve() {
        boolean[][] visited = new boolean[20][20];
        int sr = 0, sc = 0;

        // find S
        for (int r = 0; r < 20; r++) {
            for (int c = 0; c < 20; c++) {
                if (grid[r][c] == 'S') {
                    sr = r;
                    sc = c;
                }
            }
        }

        return dfs(sr, sc, visited); // start the search
    }

    // DFS: try moving up/down/left/right
    private boolean dfs(int r, int c, boolean[][] visited) {

        // out of bounds = no
        if (r < 0 || r >= 20 || c < 0 || c >= 20)
            return false;

        // wall or already been here = no
        if (grid[r][c] == '#' || visited[r][c])
            return false;

        // if we hit E, we’re done
        if (grid[r][c] == 'E')
            return true;

        visited[r][c] = true; // mark this spot so we don't loop

        // try all 4 directions
        return dfs(r+1,c,visited) ||
               dfs(r-1,c,visited) ||
               dfs(r,c+1,visited) ||
               dfs(r,c-1,visited);
    }

    // print YES or NO
    public String toString() {
        return "Maze: " + (solvable ? "YES" : "NO");
    }
}
