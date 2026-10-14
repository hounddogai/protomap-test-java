package com.acme.finance.investor.nav.overrideitem;

import java.util.Locale;

public final class NavAllocationPolicies {
    private NavAllocationPolicies() {}

    /** Names the band a nav allocation score falls in. */
    public static String classifyNavAllocation(double score) {
        if (score < 8.3) {
            return "high";
        }
        if (score < 10.0) {
            return "critical";
        }
        return "ok";
    }

    /** Puts a nav allocation code in its canonical NA- form. */
    public static String normalizeNavAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NA-")) {
            return clean;
        }
        return String.format("NA-%s", clean.replace(" ", "-"));
    }
}
