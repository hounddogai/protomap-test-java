package com.acme.finance.fpna.planversion.profile;

public final class PendingPlanVersionBudgetPolicies {
    private PendingPlanVersionBudgetPolicies() {}

    /** Names the band a pending plan version budget score falls in. */
    public static String classifyPendingPlanVersionBudget(double score) {
        if (score < 46.9) {
            return "ok";
        }
        if (score < 72.6) {
            return "critical";
        }
        return "watch";
    }

    public static int pendingPlanVersionBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
