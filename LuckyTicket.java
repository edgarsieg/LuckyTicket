import java.util.Random;

public class LuckyTicket {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Iveskite 6 skaitmenu bilieto numeri.");
            return;
        }

        String t = args[0];

        if (t.length() != 6) {
            System.out.println("Bilietas turi tureti 6 skaitmenis.");
            return;
        }

        int s1 = 0;
        int s2 = 0;

        for (int i = 0; i < 3; i++) {
            s1 += t.charAt(i) - '0';
            s2 += t.charAt(i + 3) - '0';
        }

        boolean skirtingi = true;
        for (int i = 0; i < 6; i++) {
            for (int j = i + 1; j < 6; j++) {
                if (t.charAt(i) == t.charAt(j)) {
                    skirtingi = false;
                }
            }
        }

        if (s1 == s2 && skirtingi) {
            System.out.println("Bilietas yra laimingas.");
        } else {
            System.out.println("Bilietas nera laimingas.");
        }

        Random r = new Random();
        int bandymai = 0;

        while (true) {
            int n = r.nextInt(1000000);
            String g = String.format("%06d", n);
            bandymai++;

            int a = 0, b = 0;
            for (int i = 0; i < 3; i++) {
                a += g.charAt(i) - '0';
                b += g.charAt(i + 3) - '0';
            }

            boolean ok = true;
            for (int i = 0; i < 6; i++) {
                for (int j = i + 1; j < 6; j++) {
                    if (g.charAt(i) == g.charAt(j)) {
                        ok = false;
                    }
                }
            }

            if (a == b && ok) {
                System.out.println("Pirmas rastas laimingas bilietas: " + g);
                System.out.println("Bandymai: " + bandymai);
                break;
            }
        }
    }
}
