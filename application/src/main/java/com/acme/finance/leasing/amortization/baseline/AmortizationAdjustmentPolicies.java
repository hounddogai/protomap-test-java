package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class AmortizationAdjustmentPolicies {
    private AmortizationAdjustmentPolicies() {}

    public static String amortizationAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static double amortizationAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
