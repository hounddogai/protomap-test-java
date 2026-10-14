package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;
import java.util.Locale;

public final class RightOfUseTierPolicies {
    private RightOfUseTierPolicies() {}

    /** Puts a right of use tier code in its canonical ROUT- form. */
    public static String normalizeRightOfUseTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUT-")) {
            return clean;
        }
        return String.format("ROUT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a right of use tier score falls in. */
    public static String classifyRightOfUseTier(double score) {
        if (score < 3.1) {
            return "critical";
        }
        if (score < 75.0) {
            return "elevated";
        }
        if (score < 96.3) {
            return "low";
        }
        return "watch";
    }

    public static int rightOfUseTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 27555.0, in order. */
    public static int rightOfUseTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27555.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
