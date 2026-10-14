package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.numbers.Numbers;

public final class LiquidityNoticePolicies {
    private LiquidityNoticePolicies() {}

    public static int liquidityNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static double liquidityNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
