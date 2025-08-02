//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // ANSI escape codes for terminal colors
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {
        String[] lyrics = {
                "සංසාරයේ මා හමුවී තියේදෝ",
                "දෑසේ ඉනාවේ මා මත් වුනාදෝ",
                "මේ හුදකලාවේ සීතල සැඳෑවේ",
                "ඔබ හමුවුනේ මා ගං තීරයේදී"
        };

        int[] delays = {
                1300, // delay before line starts
                2000,
                2500,
                2300
        };

        String[] colors = {RED, GREEN, YELLOW, CYAN};

        int typingDelay = 120; // delay between characters (ms)

        for (int i = 0; i < lyrics.length; i++) {
            try {
                Thread.sleep(delays[i]); // pause before line starts
                String color = colors[i % colors.length];
                String line = lyrics[i];
                System.out.print(color);
                for (char c : line.toCharArray()) {
                    System.out.print(c);
                    System.out.flush(); // make sure each char prints immediately
                    Thread.sleep(typingDelay);
                }
                System.out.println(RESET); // reset color and move to next line
            } catch (InterruptedException e) {
                System.err.println("Interrupted!");
            }
        }

        // Ending message
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // ignore
        }
//        System.out.println(PURPLE + "\n--- End of lyrics ---" + RESET);
    }
}