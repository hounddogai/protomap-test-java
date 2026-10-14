package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.numbers.Numbers;

public final class PeriodCloseThresholdPolicies {
    private PeriodCloseThresholdPolicies() {}

    public static String periodCloseThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double periodCloseThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int periodCloseThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
