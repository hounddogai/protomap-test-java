package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SeasonalLiquidityRequestPolicies {
    private SeasonalLiquidityRequestPolicies() {}

    public static double seasonalLiquidityRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String seasonalLiquidityRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 59045.0, in order. */
    public static int seasonalLiquidityRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59045.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
