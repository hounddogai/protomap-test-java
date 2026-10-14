package com.acme.finance.fpna.variance.bundle;

public final class VarianceQuotaPolicies {
    private VarianceQuotaPolicies() {}

    public static int varianceQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a variance quota score falls in. */
    public static String classifyVarianceQuota(double score) {
        if (score < 17.1) {
            return "medium";
        }
        if (score < 26.3) {
            return "minimal";
        }
        if (score < 30.9) {
            return "high";
        }
        if (score < 49.9) {
            return "watch";
        }
        return "low";
    }
}
