package com.acme.finance.investor.allocation.variance;

import java.util.Locale;

public final class AllocationVariancePolicies {
    private AllocationVariancePolicies() {}

    /** Puts a allocation variance code in its canonical AV- form. */
    public static String normalizeAllocationVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AV-")) {
            return clean;
        }
        return String.format("AV-%s", clean.replace(" ", "-"));
    }

    /** Names the band a allocation variance score falls in. */
    public static String classifyAllocationVariance(double score) {
        if (score < 8.0) {
            return "watch";
        }
        if (score < 43.7) {
            return "elevated";
        }
        if (score < 50.0) {
            return "low";
        }
        if (score < 79.1) {
            return "medium";
        }
        return "minimal";
    }
}
