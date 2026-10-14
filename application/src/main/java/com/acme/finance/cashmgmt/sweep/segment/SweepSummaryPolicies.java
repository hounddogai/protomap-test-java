package com.acme.finance.cashmgmt.sweep.segment;

public final class SweepSummaryPolicies {
    private SweepSummaryPolicies() {}

    public static int sweepSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a sweep summary score falls in. */
    public static String classifySweepSummary(double score) {
        if (score < 8.1) {
            return "critical";
        }
        if (score < 38.0) {
            return "ok";
        }
        if (score < 40.7) {
            return "low";
        }
        return "watch";
    }
}
