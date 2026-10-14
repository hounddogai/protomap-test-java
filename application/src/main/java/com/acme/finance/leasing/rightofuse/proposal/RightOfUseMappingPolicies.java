package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class RightOfUseMappingPolicies {
    private RightOfUseMappingPolicies() {}

    public static String rightOfUseMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double rightOfUseMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
