package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;
import java.util.Locale;

public final class FallbackRemeasurementDigestPolicies {
    private FallbackRemeasurementDigestPolicies() {}

    /** Names the band a fallback remeasurement digest score falls in. */
    public static String classifyFallbackRemeasurementDigest(double score) {
        if (score < 21.9) {
            return "ok";
        }
        if (score < 52.3) {
            return "low";
        }
        return "critical";
    }

    public static int fallbackRemeasurementDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 57246.0, in order. */
    public static int fallbackRemeasurementDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57246.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback remeasurement digest code in its canonical FRD- form. */
    public static String normalizeFallbackRemeasurementDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FRD-")) {
            return clean;
        }
        return String.format("FRD-%s", clean.replace(" ", "-"));
    }
}
