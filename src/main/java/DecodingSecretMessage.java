import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DecodingSecretMessage {

    private URL url;
    private static final String PUBLIC_DOCUMENT = "/pub";
    private static final String EXPORT_FORMAT_HTML = "?output=html";
    private static final String GOOGLE_DOC_URL = "https://docs.google.com";
    private static final int X_COORDINATE_COLUMN = 0;
    private static final int Y_COORDINATE_ROW = 1;
    private static final String URL_PARA_TESTE = "https://docs.google.com/document/d/e/2PACX-1vTMOmshQe8YvaRXi6gEPKKlsC6UpFJSMAk4mQjLm_u1gmHdVVTaeh7nBNFBRlui0sTZ-snGwZM4DBCT/pub";

    public static void main(String[] args) {
        DecodingSecretMessage app = new DecodingSecretMessage();
        app.readUrl();

        if (app.getUrl() == null) {
            System.out.println("No valid URL provided. Exiting.");
            return;
        }

        decodeSecretMessage(app.getUrl().toString());
    }

    // Entry point for the decoding logic: fetches, parses, builds and prints the grid
    public static void decodeSecretMessage(String urlString) {
        String html = fetchHtml(urlString);
        if (html == null) return;

        List<int[]> coordinates = new ArrayList<>();
        List<String> characters = new ArrayList<>();
        parseTable(html, coordinates, characters);

        String[][] grid = buildGrid(coordinates, characters);
        printGrid(grid);
    }

    // Fetches the Google Doc as HTML and returns it as a String
    private static String fetchHtml(String urlString) {
        try {
            String htmlUrl = urlString.replace(PUBLIC_DOCUMENT, PUBLIC_DOCUMENT + EXPORT_FORMAT_HTML);
            URL exportUrl = new URL(htmlUrl);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(exportUrl.openStream())
            );

            StringBuilder html = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                html.append(line);
            }

            reader.close();
            return html.toString();

        } catch (Exception e) {
            System.out.println("Failed to fetch document: " + e.getMessage());
            return null;
        }
    }

    // Parses the HTML table and populates coordinates and characters lists
    private static void parseTable(String html, List<int[]> coordinates, List<String> characters) {
        Document doc = Jsoup.parse(html);
        Elements rows = doc.select("table tr");

        boolean isHeader = true;
        for (Element row : rows) {
            if (isHeader) { isHeader = false; continue; }

            Elements cells = row.select("td");
            if (cells.size() < 3) continue;

            int x = Integer.parseInt(cells.get(0).text().trim());
            String character = cells.get(1).text().trim();
            int y = Integer.parseInt(cells.get(2).text().trim());

            coordinates.add(new int[]{x, y});
            characters.add(character);
        }
    }

    // Builds a 2D grid filled with spaces, then places each character at its (x, y) position
    private static String[][] buildGrid(List<int[]> coordinates, List<String> characters) {
        int maxX = getMax(coordinates, X_COORDINATE_COLUMN);
        int maxY = getMax(coordinates, Y_COORDINATE_ROW);

        String[][] grid = initializeGrid(maxX, maxY);
        fillGrid(grid, coordinates, characters);

        return grid;
    }

    // Returns the maximum value for a given axis (0 = x, 1 = y) across all coordinates
    private static int getMax(List<int[]> coordinates, int axis) {
        int max = 0;
        for (int[] coord : coordinates) {
            if (coord[axis] > max) max = coord[axis];
        }
        return max;
    }

    // Creates an empty grid filled with spaces
    private static String[][] initializeGrid(int maxX, int maxY) {
        String[][] grid = new String[maxY + 1][maxX + 1];
        for (int row = 0; row <= maxY; row++)
            for (int col = 0; col <= maxX; col++)
                grid[row][col] = " ";
        return grid;
    }

    // Places each character into its correct position in the grid
    private static void fillGrid(String[][] grid, List<int[]> coordinates, List<String> characters) {
        for (int i = 0; i < coordinates.size(); i++) {
            int x = coordinates.get(i)[X_COORDINATE_COLUMN];
            int y = coordinates.get(i)[Y_COORDINATE_ROW];
            grid[y][x] = characters.get(i);
        }
    }

    // Prints the grid from bottom to top so that y=0 appears at the top
    private static void printGrid(String[][] grid) {
        for (int row = grid.length - 1; row >= 0; row--) {
            StringBuilder sb = new StringBuilder();
            for (String cell : grid[row]) sb.append(cell);
            System.out.println(sb);
        }
    }

    // Prompts the user for a URL in a loop until a valid and secure one is provided
    private void readUrl() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Write the url:");
            String input = sc.nextLine();

            if (!isSecureUrl(input)) {
                System.out.println("URL must start with https://docs.google.com and end with /pub");
                continue;
            }
            try {
                setUrl(input);
                break;
            } catch (MalformedURLException e) {
                System.out.println("Invalid URL. Try again.");
            }
        }
        sc.close();
    }

    // Validates that the URL is a published Google Docs link
    private boolean isSecureUrl(String url) {
        return url.startsWith(GOOGLE_DOC_URL) && url.endsWith(PUBLIC_DOCUMENT);
    }

    public URL getUrl() { return url; }

    public void setUrl(String url) throws MalformedURLException {
        this.url = new URL(url);
    }
}