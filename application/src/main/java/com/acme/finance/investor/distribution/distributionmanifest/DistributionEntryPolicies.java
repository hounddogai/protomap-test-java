package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;
import java.util.Locale;

public final class DistributionEntryPolicies {
    private DistributionEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 88686.0, in order. */
    public static int distributionEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a distribution entry code in its canonical DE- form. */
    public static String normalizeDistributionEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DE-")) {
            return clean;
        }
        return String.format("DE-%s", clean.replace(" ", "-"));
    }

    /** Names the band a distribution entry score falls in. */
    public static String classifyDistributionEntry(double score) {
        if (score < 18.4) {
            return "low";
        }
        if (score < 84.0) {
            return "minimal";
        }
        if (score < 90.8) {
            return "high";
        }
        return "critical";
    }
}
