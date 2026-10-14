package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;
import java.util.Locale;

public final class RightOfUseSummaryPolicies {
    private RightOfUseSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 76851.0, in order. */
    public static int rightOfUseSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76851.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a right of use summary score falls in. */
    public static String classifyRightOfUseSummary(double score) {
        if (score < 39.5) {
            return "critical";
        }
        if (score < 40.3) {
            return "low";
        }
        if (score < 58.6) {
            return "watch";
        }
        return "elevated";
    }

    /** Puts a right of use summary code in its canonical ROUS- form. */
    public static String normalizeRightOfUseSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUS-")) {
            return clean;
        }
        return String.format("ROUS-%s", clean.replace(" ", "-"));
    }
}
