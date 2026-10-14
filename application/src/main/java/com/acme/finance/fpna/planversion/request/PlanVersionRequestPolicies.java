package com.acme.finance.fpna.planversion.request;

public final class PlanVersionRequestPolicies {
    private PlanVersionRequestPolicies() {}

    public static int planVersionRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a plan version request score falls in. */
    public static String classifyPlanVersionRequest(double score) {
        if (score < 2.4) {
            return "high";
        }
        if (score < 33.7) {
            return "medium";
        }
        if (score < 81.4) {
            return "critical";
        }
        return "watch";
    }
}
