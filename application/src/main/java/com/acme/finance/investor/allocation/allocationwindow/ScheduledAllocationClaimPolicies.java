package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledAllocationClaimPolicies {
    private ScheduledAllocationClaimPolicies() {}

    /** Names the band a scheduled allocation claim score falls in. */
    public static String classifyScheduledAllocationClaim(double score) {
        if (score < 45.7) {
            return "minimal";
        }
        if (score < 73.3) {
            return "elevated";
        }
        return "critical";
    }

    public static double scheduledAllocationClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.38;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int scheduledAllocationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
