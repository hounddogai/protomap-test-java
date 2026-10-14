package com.acme.finance.investor.allocation.entry;

import java.util.Locale;

public final class AllocationEntryPolicies {
    private AllocationEntryPolicies() {}

    /** Names the band a allocation entry score falls in. */
    public static String classifyAllocationEntry(double score) {
        if (score < 28.5) {
            return "watch";
        }
        if (score < 30.6) {
            return "elevated";
        }
        if (score < 98.1) {
            return "minimal";
        }
        return "medium";
    }

    /** Puts a allocation entry code in its canonical AE- form. */
    public static String normalizeAllocationEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AE-")) {
            return clean;
        }
        return String.format("AE-%s", clean.replace(" ", "-"));
    }
}
