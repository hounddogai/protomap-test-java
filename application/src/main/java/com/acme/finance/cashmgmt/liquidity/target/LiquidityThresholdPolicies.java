package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquidityThresholdPolicies {
    private LiquidityThresholdPolicies() {}

    public static String liquidityThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int liquidityThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
