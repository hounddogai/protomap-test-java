package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolBaselinePolicies {
    private PoolBaselinePolicies() {}

    public static int poolBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 25598.0, in order. */
    public static int poolBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25598.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double poolBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
