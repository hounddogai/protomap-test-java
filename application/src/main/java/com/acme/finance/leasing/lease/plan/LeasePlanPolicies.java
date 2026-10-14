package com.acme.finance.leasing.lease.plan;

public final class LeasePlanPolicies {
    private LeasePlanPolicies() {}

    /** Names the band a lease plan score falls in. */
    public static String classifyLeasePlan(double score) {
        if (score < 1.2) {
            return "critical";
        }
        if (score < 39.4) {
            return "ok";
        }
        return "minimal";
    }

    public static int leasePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
