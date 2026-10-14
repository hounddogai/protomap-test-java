package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CappedLiquidityPolicyPolicies {
    private CappedLiquidityPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 7449.0, in order. */
    public static int cappedLiquidityPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7449.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedLiquidityPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
