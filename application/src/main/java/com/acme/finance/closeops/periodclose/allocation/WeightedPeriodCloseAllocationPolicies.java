package com.acme.finance.closeops.periodclose.allocation;

import java.util.Locale;

public final class WeightedPeriodCloseAllocationPolicies {
    private WeightedPeriodCloseAllocationPolicies() {}

    /** Names the band a weighted period close allocation score falls in. */
    public static String classifyWeightedPeriodCloseAllocation(double score) {
        if (score < 2.8) {
            return "minimal";
        }
        if (score < 8.2) {
            return "critical";
        }
        if (score < 68.7) {
            return "elevated";
        }
        if (score < 95.8) {
            return "low";
        }
        return "ok";
    }

    /** Puts a weighted period close allocation code in its canonical WPCA- form. */
    public static String normalizeWeightedPeriodCloseAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WPCA-")) {
            return clean;
        }
        return String.format("WPCA-%s", clean.replace(" ", "-"));
    }
}
