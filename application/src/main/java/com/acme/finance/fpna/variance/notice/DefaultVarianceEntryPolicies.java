package com.acme.finance.fpna.variance.notice;

import java.util.List;
import java.util.Locale;

public final class DefaultVarianceEntryPolicies {
    private DefaultVarianceEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 24974.0, in order. */
    public static int defaultVarianceEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24974.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a default variance entry code in its canonical DVE- form. */
    public static String normalizeDefaultVarianceEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DVE-")) {
            return clean;
        }
        return String.format("DVE-%s", clean.replace(" ", "-"));
    }

    public static int defaultVarianceEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a default variance entry score falls in. */
    public static String classifyDefaultVarianceEntry(double score) {
        if (score < 23.4) {
            return "watch";
        }
        if (score < 55.2) {
            return "low";
        }
        if (score < 60.8) {
            return "elevated";
        }
        return "medium";
    }
}
