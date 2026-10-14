package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RegionalLiquidityExceptionPolicies {
    private RegionalLiquidityExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 71379.0, in order. */
    public static int regionalLiquidityExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71379.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double regionalLiquidityExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a regional liquidity exception score falls in. */
    public static String classifyRegionalLiquidityException(double score) {
        if (score < 2.1) {
            return "watch";
        }
        if (score < 3.9) {
            return "low";
        }
        if (score < 15.1) {
            return "critical";
        }
        return "elevated";
    }

    public static String regionalLiquidityExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
