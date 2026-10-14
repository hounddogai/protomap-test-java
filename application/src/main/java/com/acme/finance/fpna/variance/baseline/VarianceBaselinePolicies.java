package com.acme.finance.fpna.variance.baseline;

public final class VarianceBaselinePolicies {
    private VarianceBaselinePolicies() {}

    public static int varianceBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a variance baseline score falls in. */
    public static String classifyVarianceBaseline(double score) {
        if (score < 8.5) {
            return "minimal";
        }
        if (score < 33.2) {
            return "high";
        }
        return "medium";
    }
}
