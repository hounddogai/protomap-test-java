package com.acme.finance.investor.distribution.rollup;

public final class DistributionTargetPolicies {
    private DistributionTargetPolicies() {}

    /** Names the band a distribution target score falls in. */
    public static String classifyDistributionTarget(double score) {
        if (score < 37.0) {
            return "low";
        }
        if (score < 62.8) {
            return "ok";
        }
        if (score < 95.7) {
            return "watch";
        }
        return "elevated";
    }

    public static int distributionTargetSpan(int start, int end) {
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
