package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StatutoryReturnRecordPolicies {
    private StatutoryReturnRecordPolicies() {}

    public static int statutoryReturnRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double statutoryReturnRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a statutory return record code in its canonical SRR- form. */
    public static String normalizeStatutoryReturnRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRR-")) {
            return clean;
        }
        return String.format("SRR-%s", clean.replace(" ", "-"));
    }
}
