package com.acme.finance.taxops.nexus.baseline;

public final class NexusBaselinePolicies {
    private NexusBaselinePolicies() {}

    /** Names the band a nexus baseline score falls in. */
    public static String classifyNexusBaseline(double score) {
        if (score < 8.3) {
            return "elevated";
        }
        if (score < 29.0) {
            return "low";
        }
        if (score < 66.8) {
            return "minimal";
        }
        return "watch";
    }

    public static int nexusBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
