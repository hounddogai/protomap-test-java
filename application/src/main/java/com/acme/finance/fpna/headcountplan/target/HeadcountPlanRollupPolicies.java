package com.acme.finance.fpna.headcountplan.target;

public final class HeadcountPlanRollupPolicies {
    private HeadcountPlanRollupPolicies() {}

    /** Names the band a headcount plan rollup score falls in. */
    public static String classifyHeadcountPlanRollup(double score) {
        if (score < 18.0) {
            return "high";
        }
        if (score < 32.3) {
            return "critical";
        }
        if (score < 74.6) {
            return "minimal";
        }
        if (score < 85.5) {
            return "ok";
        }
        return "low";
    }

    public static int headcountPlanRollupSpan(int start, int end) {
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
