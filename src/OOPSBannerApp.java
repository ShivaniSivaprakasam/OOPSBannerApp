import java.util.Scanner;

public class OOPSBannerApp {

    static String[] getOPattern() {
        return new String[]{
                " *** ",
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
                " *** ",
                "    *",
                "    *",
                "**** "
        };
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter banner text: ");
        String text = sc.nextLine().toUpperCase();

        String[][] patterns = new String[text.length()][];

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'O') patterns[i] = getOPattern();
            else if (ch == 'P') patterns[i] = getPPattern();
            else if (ch == 'S') patterns[i] = getSPattern();
            else patterns[i] = new String[]{" ", " ", " ", " ", " ", " "};
        }

        int rows = 6;
        int width = 0;

        for (String[] p : patterns)
            width += p[0].length() + 2;

        // Print top border
        for (int i = 0; i < width; i++) System.out.print("*");
        System.out.println();

        // Print banner
        for (int r = 0; r < rows; r++) {
            for (String[] p : patterns) {
                System.out.print(p[r] + "  ");
            }
            System.out.println();
        }

        // Print bottom border
        for (int i = 0; i < width; i++) System.out.print("*");
    }
}
