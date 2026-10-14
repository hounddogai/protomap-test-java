package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.Locale;

public final class ScheduledRenewalRollupPolicies {
    private ScheduledRenewalRollupPolicies() {}

    public static int scheduledRenewalRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a scheduled renewal rollup score falls in. */
    public static String classifyScheduledRenewalRollup(double score) {
        if (score < 6.5) {
            return "medium";
        }
        if (score < 24.4) {
            return "minimal";
        }
        if (score < 54.0) {
            return "high";
        }
        if (score < 86.1) {
            return "critical";
        }
        return "watch";
    }

    /** Puts a scheduled renewal rollup code in its canonical SRR- form. */
    public static String normalizeScheduledRenewalRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRR-")) {
            return clean;
        }
        return String.format("SRR-%s", clean.replace(" ", "-"));
    }
}
