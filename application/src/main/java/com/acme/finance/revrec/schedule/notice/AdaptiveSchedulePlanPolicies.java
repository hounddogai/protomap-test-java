package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.numbers.Numbers;

public final class AdaptiveSchedulePlanPolicies {
    private AdaptiveSchedulePlanPolicies() {}

    public static int adaptiveSchedulePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double adaptiveSchedulePlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.83;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
