import java.util.*;

public class OOPSBannerApp {

    static String[] getOPattern() {
        return new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };
    }

    static String[] getPPattern() {
        return new String[]{
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        };
    }

    static String[] getSPattern() {
        return new String[]{
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        };
    }

    static Map<Character, String[]> createCharacterPatterns() {
        Map<Character, String[]> map = new HashMap<>();
        map.put('O', getOPattern());
        map.put('P', getPPattern());
        map.put('S', getSPattern());
        return map;
    }

    static void displayBanner(String message, Map<Character, String[]> patterns) {
        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();
            for (char c : message.toCharArray()) {
                line.append(patterns.get(c)[row]).append("  ");
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        Map<Character, String[]> patterns = createCharacterPatterns();
        displayBanner("OOPS", patterns);
    }
}
