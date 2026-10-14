package com.acme.finance.fpna.driver.summary;

public final class PendingDriverSummaryPolicies {
    private PendingDriverSummaryPolicies() {}

    /** Names the band a pending driver summary score falls in. */
    public static String classifyPendingDriverSummary(double score) {
        if (score < 70.4) {
            return "critical";
        }
        if (score < 97.9) {
            return "high";
        }
        return "minimal";
    }

    public static int pendingDriverSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
