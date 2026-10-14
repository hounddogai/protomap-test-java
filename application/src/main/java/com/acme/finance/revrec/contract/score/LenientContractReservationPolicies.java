package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientContractReservationPolicies {
    private LenientContractReservationPolicies() {}

    public static String lenientContractReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a lenient contract reservation code in its canonical LCR- form. */
    public static String normalizeLenientContractReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCR-")) {
            return clean;
        }
        return String.format("LCR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient contract reservation score falls in. */
    public static String classifyLenientContractReservation(double score) {
        if (score < 5.1) {
            return "medium";
        }
        if (score < 23.3) {
            return "low";
        }
        if (score < 74.2) {
            return "elevated";
        }
        if (score < 92.7) {
            return "minimal";
        }
        return "critical";
    }

    public static double lenientContractReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
