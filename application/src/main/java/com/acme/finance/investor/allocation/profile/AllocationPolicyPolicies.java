package com.acme.finance.investor.allocation.profile;

import java.util.Locale;

public final class AllocationPolicyPolicies {
    private AllocationPolicyPolicies() {}

    /** Puts a allocation policy code in its canonical AP- form. */
    public static String normalizeAllocationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a allocation policy score falls in. */
    public static String classifyAllocationPolicy(double score) {
        if (score < 9.8) {
            return "critical";
        }
        if (score < 19.4) {
            return "ok";
        }
        if (score < 73.2) {
            return "medium";
        }
        return "watch";
    }
}
