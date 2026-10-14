package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolMetricPolicies {
    private PoolMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 21462.0, in order. */
    public static int poolMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21462.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double poolMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
