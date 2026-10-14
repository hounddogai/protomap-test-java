package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledPlanVersionRollupPolicies {
    private ScheduledPlanVersionRollupPolicies() {}

    public static String scheduledPlanVersionRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a scheduled plan version rollup score falls in. */
    public static String classifyScheduledPlanVersionRollup(double score) {
        if (score < 2.5) {
            return "high";
        }
        if (score < 14.7) {
            return "ok";
        }
        return "minimal";
    }
}
