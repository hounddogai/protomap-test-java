package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;

public final class CappedLiquidityDigestPolicies {
    private CappedLiquidityDigestPolicies() {}

    public static int cappedLiquidityDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 96263.0, in order. */
    public static int cappedLiquidityDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96263.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
