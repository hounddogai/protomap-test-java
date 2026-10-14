package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.numbers.Numbers;

public final class LimitBreachMilestonePolicies {
    private LimitBreachMilestonePolicies() {}

    public static int limitBreachMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a limit breach milestone score falls in. */
    public static String classifyLimitBreachMilestone(double score) {
        if (score < 28.7) {
            return "critical";
        }
        if (score < 71.0) {
            return "high";
        }
        return "minimal";
    }

    public static String limitBreachMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
