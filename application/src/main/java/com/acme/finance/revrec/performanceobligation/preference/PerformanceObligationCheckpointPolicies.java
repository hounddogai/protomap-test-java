package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.numbers.Numbers;

public final class PerformanceObligationCheckpointPolicies {
    private PerformanceObligationCheckpointPolicies() {}

    public static String performanceObligationCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double performanceObligationCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.8;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
