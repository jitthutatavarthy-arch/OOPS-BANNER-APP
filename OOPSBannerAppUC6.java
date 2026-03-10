public class OOPSBannerAppUC6 {

    public static void main(String[] args) {
        // Build banner using helper methods
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        // Assemble OOPS: O O P S
        for (int i = 0; i < 7; i++) { // 7 lines per character
            String line = oPattern[i] + " " + oPattern[i] + " " + pPattern[i] + " " + sPattern[i];
            System.out.println(line);
        }
    }

    // Static helper method to generate 'O'
    public static String[] getOPattern() {
        return new String[]{
                " *****  ",
                "*     * ",
                "*     * ",
                "*     * ",
                "*     * ",
                "*     * ",
                " *****  "
        };
    }

    // Static helper method to generate 'P'
    public static String[] getPPattern() {
        return new String[]{
                "******  ",
                "*     * ",
                "*     * ",
                "******  ",
                "*       ",
                "*       ",
                "*       "
        };
    }

    // Static helper method to generate 'S'
    public static String[] getSPattern() {
        return new String[]{
                " *****  ",
                "*       ",
                "*       ",
                " *****  ",
                "      * ",
                "      * ",
                " *****  "
        };
    }
}