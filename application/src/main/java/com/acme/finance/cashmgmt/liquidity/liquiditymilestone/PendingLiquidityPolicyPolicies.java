package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingLiquidityPolicyPolicies {
    private PendingLiquidityPolicyPolicies() {}

    /** Names the band a pending liquidity policy score falls in. */
    public static String classifyPendingLiquidityPolicy(double score) {
        if (score < 25.5) {
            return "elevated";
        }
        if (score < 35.8) {
            return "minimal";
        }
        return "medium";
    }

    public static double pendingLiquidityPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
