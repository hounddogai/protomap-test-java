package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalCovenantReservationPolicies {
    private GlobalCovenantReservationPolicies() {}

    public static double globalCovenantReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a global covenant reservation code in its canonical GCR- form. */
    public static String normalizeGlobalCovenantReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCR-")) {
            return clean;
        }
        return String.format("GCR-%s", clean.replace(" ", "-"));
    }
}
