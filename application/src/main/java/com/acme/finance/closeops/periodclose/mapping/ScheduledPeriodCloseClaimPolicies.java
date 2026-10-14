package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledPeriodCloseClaimPolicies {
    private ScheduledPeriodCloseClaimPolicies() {}

    public static int scheduledPeriodCloseClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a scheduled period close claim score falls in. */
    public static String classifyScheduledPeriodCloseClaim(double score) {
        if (score < 13.6) {
            return "low";
        }
        if (score < 48.7) {
            return "critical";
        }
        if (score < 65.6) {
            return "watch";
        }
        if (score < 76.6) {
            return "medium";
        }
        return "high";
    }

    public static String scheduledPeriodCloseClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double scheduledPeriodCloseClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
