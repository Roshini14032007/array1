import java.util.Arrays;

class GridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Ravi", 100, 85.5},
            {"Arun", 200, 90.5}
        };

        Object[][] sheet2 = {
            {"Ravi", 100, 85.5},
            {"Arun", 200, 90.5}
        };

        System.out.println("Sheets Equal: " +
                areSheetsEqual(sheet1, sheet2));

        System.out.println("Sheet 1 Digest: " +
                sheetDigest(sheet1));

        System.out.println("Sheet 2 Digest: " +
                sheetDigest(sheet2));

        System.out.println("Digests Equal: " +
                (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}