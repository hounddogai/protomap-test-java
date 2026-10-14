package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.numbers.Numbers;

public final class CommitmentAdjustmentPolicies {
    private CommitmentAdjustmentPolicies() {}

    public static String commitmentAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double commitmentAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
