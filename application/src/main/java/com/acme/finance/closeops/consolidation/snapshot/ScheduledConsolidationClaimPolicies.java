package com.acme.finance.closeops.consolidation.snapshot;

public final class ScheduledConsolidationClaimPolicies {
    private ScheduledConsolidationClaimPolicies() {}

    public static int scheduledConsolidationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a scheduled consolidation claim score falls in. */
    public static String classifyScheduledConsolidationClaim(double score) {
        if (score < 74.5) {
            return "elevated";
        }
        if (score < 93.3) {
            return "high";
        }
        return "ok";
    }
}
