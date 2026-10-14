package com.acme.finance.fpna.variance.forecast;

public final class VarianceItemPolicies {
    private VarianceItemPolicies() {}

    public static int varianceItemSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a variance item score falls in. */
    public static String classifyVarianceItem(double score) {
        if (score < 18.7) {
            return "ok";
        }
        if (score < 24.6) {
            return "watch";
        }
        return "medium";
    }
}
