package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolRulePolicies {
    private PoolRulePolicies() {}

    public static String poolRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 92451.0, in order. */
    public static int poolRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92451.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
