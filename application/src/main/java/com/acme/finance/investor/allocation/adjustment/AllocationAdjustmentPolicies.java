package com.acme.finance.investor.allocation.adjustment;

import java.util.Locale;

public final class AllocationAdjustmentPolicies {
    private AllocationAdjustmentPolicies() {}

    /** Names the band a allocation adjustment score falls in. */
    public static String classifyAllocationAdjustment(double score) {
        if (score < 18.8) {
            return "high";
        }
        if (score < 37.7) {
            return "watch";
        }
        if (score < 92.0) {
            return "minimal";
        }
        return "critical";
    }

    /** Puts a allocation adjustment code in its canonical AA- form. */
    public static String normalizeAllocationAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AA-")) {
            return clean;
        }
        return String.format("AA-%s", clean.replace(" ", "-"));
    }
}
