package com.acme.finance.closeops.consolidation.plan;

import java.util.List;
import java.util.Locale;

public final class ConsolidationWindowPolicies {
    private ConsolidationWindowPolicies() {}

    /** Names the band a consolidation window score falls in. */
    public static String classifyConsolidationWindow(double score) {
        if (score < 9.9) {
            return "low";
        }
        if (score < 35.6) {
            return "minimal";
        }
        return "high";
    }

    /** Puts a consolidation window code in its canonical CW- form. */
    public static String normalizeConsolidationWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CW-")) {
            return clean;
        }
        return String.format("CW-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 5194.0, in order. */
    public static int consolidationWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5194.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
