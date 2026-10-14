package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LiquidityAllocationPolicies {
    private LiquidityAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 18913.0, in order. */
    public static int liquidityAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18913.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String liquidityAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a liquidity allocation score falls in. */
    public static String classifyLiquidityAllocation(double score) {
        if (score < 42.1) {
            return "watch";
        }
        if (score < 64.3) {
            return "ok";
        }
        if (score < 83.0) {
            return "critical";
        }
        return "medium";
    }
}
