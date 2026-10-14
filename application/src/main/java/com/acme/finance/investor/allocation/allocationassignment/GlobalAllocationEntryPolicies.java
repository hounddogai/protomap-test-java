package com.acme.finance.investor.allocation.allocationassignment;

public final class GlobalAllocationEntryPolicies {
    private GlobalAllocationEntryPolicies() {}

    public static int globalAllocationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a global allocation entry score falls in. */
    public static String classifyGlobalAllocationEntry(double score) {
        if (score < 48.6) {
            return "high";
        }
        if (score < 51.8) {
            return "minimal";
        }
        if (score < 57.0) {
            return "ok";
        }
        if (score < 61.5) {
            return "elevated";
        }
        return "critical";
    }
}
