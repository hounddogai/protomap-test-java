package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquidityAdjustmentPolicies {
    private LiquidityAdjustmentPolicies() {}

    public static String liquidityAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double liquidityAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.07;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
