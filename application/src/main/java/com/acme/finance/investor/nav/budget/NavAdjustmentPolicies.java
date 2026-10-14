package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.numbers.Numbers;

public final class NavAdjustmentPolicies {
    private NavAdjustmentPolicies() {}

    /** Names the band a nav adjustment score falls in. */
    public static String classifyNavAdjustment(double score) {
        if (score < 26.9) {
            return "watch";
        }
        if (score < 72.5) {
            return "high";
        }
        return "low";
    }

    public static int navAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double navAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
