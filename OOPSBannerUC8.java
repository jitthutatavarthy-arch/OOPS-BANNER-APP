import java.util.HashMap;
import java.util.Map;

public class OOPSBannerUC8 {

    // Utility method to create character pattern map
    public static Map<Character, String[]> createCharacterPatternMap() {

        Map<Character, String[]> patternMap = new HashMap<>();

        // Pattern for O
        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        // Pattern for P
        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        // Pattern for S
        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });

        return patternMap;
    }

    // Utility method to render banner message
    public static void displayBanner(String message, Map<Character, String[]> patternMap) {

        int height = 5; // each character has 5 rows

        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            for (int i = 0; i < message.length(); i++) {

                char ch = message.charAt(i);

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                }
            }

            System.out.println(line.toString());
        }
    }

    // Main Method
    public static void main(String[] args) {

        String message = "OOPS";

        // create pattern map
        Map<Character, String[]> patternMap = createCharacterPatternMap();

        // display banner
        displayBanner(message, patternMap);
    }
}