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

        String[] O1 = getOPattern();
        String[] O2 = getOPattern();
        String[] P  = getPPattern();
        String[] S  = getSPattern();

        for (int i = 0; i < 6; i++) {
            System.out.println(O1[i] + "  " + O2[i] + "  " + P[i] + "  " + S[i]);
        }
    }
}
