package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictFilingEntryPolicies {
    private StrictFilingEntryPolicies() {}

    /** Puts a strict filing entry code in its canonical SFE- form. */
    public static String normalizeStrictFilingEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFE-")) {
            return clean;
        }
        return String.format("SFE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a strict filing entry score falls in. */
    public static String classifyStrictFilingEntry(double score) {
        if (score < 8.6) {
            return "minimal";
        }
        if (score < 90.7) {
            return "ok";
        }
        return "critical";
    }

    public static double strictFilingEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
