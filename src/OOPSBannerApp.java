import java.util.ArrayList;
import java.util.List;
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

        List<String[]> patterns = new ArrayList<>();

        for (char ch : text.toCharArray()) {
            if (ch == 'O') patterns.add(getOPattern());
            else if (ch == 'P') patterns.add(getPPattern());
            else if (ch == 'S') patterns.add(getSPattern());
        }

        int rows = 6;
        int width = 0;
        for (String[] p : patterns) {
            width += p[0].length() + 2;
        }

        String border = "";
        for (int i = 0; i < width; i++) border += "*";

        List<String> banner = new ArrayList<>();
        banner.add(border);

        for (int r = 0; r < rows; r++) {
            String line = "";
            for (String[] p : patterns) {
                line += p[r] + "  ";
            }
            banner.add(line);
        }

        banner.add(border);

        for (String line : banner) {
            System.out.println(line);
        }
    }
}
