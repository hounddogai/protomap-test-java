package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;

public final class SeasonalLiquidityMetricPolicies {
    private SeasonalLiquidityMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 29245.0, in order. */
    public static int seasonalLiquidityMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29245.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalLiquidityMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
