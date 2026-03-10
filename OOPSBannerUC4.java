public class OOPSBannerUC4 {

    public static void main (String[] args) {

        // Create String array to hold 7 banner lines
        String[] banner = new String[7];

        // Populate banner lines using String.join()
        banner[0] = String.join("   ",
                " ***** ",
                " ***** ",
                " ***** ",
                " ***** ");

        banner[1] = String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "*     *");

        banner[2] = String.join("   ",
                "*     *",
                "*     *",
                "*     *",
                "*     *");

        banner[3] = String.join("   ",
                "*     *",
                " ***** ",
                " ***** ",
                " ***** ");

        banner[4] = String.join("   ",
                "*     *",
                "*      ",
                "      *",
                "*      ");

        banner[5] = String.join("   ",
                "*     *",
                "*      ",
                "      *",
                "*      ");

        banner[6] = String.join("   ",
                " ***** ",
                "*      ",
                " ***** ",
                " ***** ");

        // Print banner using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}