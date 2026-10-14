package com.acme.finance.closeops.accrual.window;

import java.util.Locale;

public final class AccrualAllocationPolicies {
    private AccrualAllocationPolicies() {}

    /** Puts a accrual allocation code in its canonical AA- form. */
    public static String normalizeAccrualAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AA-")) {
            return clean;
        }
        return String.format("AA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a accrual allocation score falls in. */
    public static String classifyAccrualAllocation(double score) {
        if (score < 8.8) {
            return "critical";
        }
        if (score < 11.9) {
            return "watch";
        }
        return "ok";
    }

    public static int accrualAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
