package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class PlanVersionDigestPolicies {
    private PlanVersionDigestPolicies() {}

    public static double planVersionDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String planVersionDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
