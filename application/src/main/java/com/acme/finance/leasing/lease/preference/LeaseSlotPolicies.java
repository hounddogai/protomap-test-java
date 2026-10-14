package com.acme.finance.leasing.lease.preference;

import java.util.Locale;

public final class LeaseSlotPolicies {
    private LeaseSlotPolicies() {}

    /** Names the band a lease slot score falls in. */
    public static String classifyLeaseSlot(double score) {
        if (score < 56.7) {
            return "ok";
        }
        if (score < 57.8) {
            return "elevated";
        }
        return "critical";
    }

    public static int leaseSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a lease slot code in its canonical LS- form. */
    public static String normalizeLeaseSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LS-")) {
            return clean;
        }
        return String.format("LS-%s", clean.replace(" ", "-"));
    }
}
