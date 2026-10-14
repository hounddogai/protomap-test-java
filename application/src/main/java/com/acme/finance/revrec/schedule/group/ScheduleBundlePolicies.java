package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduleBundlePolicies {
    private ScheduleBundlePolicies() {}

    public static int scheduleBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double scheduleBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.4;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
