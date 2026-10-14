package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.numbers.Numbers;

public final class PrimarySweepForecastPolicies {
    private PrimarySweepForecastPolicies() {}

    public static int primarySweepForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static double primarySweepForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
