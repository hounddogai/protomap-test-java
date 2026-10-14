package com.acme.finance.taxops.filing.manifest;

import java.util.List;

public final class AdaptiveFilingManifestPolicies {
    private AdaptiveFilingManifestPolicies() {}

    /** Names the band a adaptive filing manifest score falls in. */
    public static String classifyAdaptiveFilingManifest(double score) {
        if (score < 35.8) {
            return "elevated";
        }
        if (score < 78.8) {
            return "critical";
        }
        return "low";
    }

    public static int adaptiveFilingManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 29797.0, in order. */
    public static int adaptiveFilingManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29797.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
