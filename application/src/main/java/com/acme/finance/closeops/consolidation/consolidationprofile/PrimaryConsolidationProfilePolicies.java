package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationProfilePolicies {
    private PrimaryConsolidationProfilePolicies() {}

    /** Puts a primary consolidation profile code in its canonical PCP- form. */
    public static String normalizePrimaryConsolidationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCP-")) {
            return clean;
        }
        return String.format("PCP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 80727.0, in order. */
    public static int primaryConsolidationProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80727.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a primary consolidation profile score falls in. */
    public static String classifyPrimaryConsolidationProfile(double score) {
        if (score < 16.5) {
            return "critical";
        }
        if (score < 20.6) {
            return "watch";
        }
        if (score < 40.6) {
            return "elevated";
        }
        if (score < 61.1) {
            return "medium";
        }
        return "low";
    }

    public static int primaryConsolidationProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
