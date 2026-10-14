package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PrimaryConsolidationReservationPolicies {
    private PrimaryConsolidationReservationPolicies() {}

    /** Puts a primary consolidation reservation code in its canonical PCR- form. */
    public static String normalizePrimaryConsolidationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCR-")) {
            return clean;
        }
        return String.format("PCR-%s", clean.replace(" ", "-"));
    }

    public static String primaryConsolidationReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double primaryConsolidationReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a primary consolidation reservation score falls in. */
    public static String classifyPrimaryConsolidationReservation(double score) {
        if (score < 21.3) {
            return "medium";
        }
        if (score < 63.3) {
            return "high";
        }
        if (score < 79.4) {
            return "watch";
        }
        if (score < 89.3) {
            return "low";
        }
        return "critical";
    }
}
