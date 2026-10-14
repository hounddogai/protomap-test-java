package com.acme.finance.closeops.periodclose.allocation;

public final class PeriodCloseProfilePolicies {
    private PeriodCloseProfilePolicies() {}

    public static int periodCloseProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a period close profile score falls in. */
    public static String classifyPeriodCloseProfile(double score) {
        if (score < 4.4) {
            return "critical";
        }
        if (score < 9.3) {
            return "medium";
        }
        if (score < 83.2) {
            return "elevated";
        }
        if (score < 95.2) {
            return "minimal";
        }
        return "high";
    }
}
