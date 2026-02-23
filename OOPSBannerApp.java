/**
 * OOPSBannerApp
 *
 * UC6: Refactor Banner Logic into Static Helper Methods
 *
 * @author ATUL-KS
 * @version 6.0
 */

public class OOPSBannerApp {

    // Static Helper Method for O
    public static String[] getOPattern() {
        return new String[]{
                "  *****   ",
                " *     *  ",
                " *     *  ",
                " *     *  ",
                " *     *  ",
                " *     *  ",
                "  *****   "
        };
    }

    // Static Helper Method for P
    public static String[] getPPattern() {
        return new String[]{
                " ******** ",
                " *      * ",
                " *      * ",
                " ******** ",
                " *        ",
                " *        ",
                " *        "
        };
    }

    // Static Helper Method for S
    public static String[] getSPattern() {
        return new String[]{
                " *******  ",
                " *        ",
                " *        ",
                "  ******  ",
                "        * ",
                "        * ",
                " *******  "
        };
    }

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = o[i] + o[i] + p[i] + s[i];
        }

        for (String line : banner) {
            System.out.println(line);
        }
    }
}
