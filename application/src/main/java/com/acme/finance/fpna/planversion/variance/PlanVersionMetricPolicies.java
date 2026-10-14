package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.numbers.Numbers;

public final class PlanVersionMetricPolicies {
    private PlanVersionMetricPolicies() {}

    public static double planVersionMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String planVersionMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
