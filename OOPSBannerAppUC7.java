import java.util.HashMap;
import java.util.Map;

public class OOPSBannerAppUC7 {

    public static class CharacterPatternMap {
        private final char character;
        private final String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // Assemble banner using a Map for faster lookup
    public static String[] assembleBanner(String word, Map<Character, CharacterPatternMap> charMap) {
        StringBuilder[] bannerLines = new StringBuilder[7];
        for (int i = 0; i < 7; i++) {
            bannerLines[i] = new StringBuilder();
        }

        for (char ch : word.toCharArray()) {
            CharacterPatternMap cpm = charMap.get(ch);
            if (cpm != null) {
                String[] pattern = cpm.getPattern();
                for (int line = 0; line < 7; line++) {
                    bannerLines[line].append(pattern[line]).append("  "); // spacing
                }
            }
        }

        String[] result = new String[7];
        for (int i = 0; i < 7; i++) {
            result[i] = bannerLines[i].toString();
        }
        return result;
    }

    public static void printBanner(String[] bannerLines) {
        for (String line : bannerLines) {
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        // Create patterns for O, P, S
        CharacterPatternMap O = new CharacterPatternMap('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        CharacterPatternMap P = new CharacterPatternMap('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });

        CharacterPatternMap S = new CharacterPatternMap('S', new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        // Store in Map for fast lookup
        Map<Character, CharacterPatternMap> charMap = new HashMap<>();
        charMap.put('O', O);
        charMap.put('P', P);
        charMap.put('S', S);

        // Word to display
        String word = "OOPS";

        // Assemble and print
        String[] bannerLines = assembleBanner(word, charMap);
        printBanner(bannerLines);
    }
}