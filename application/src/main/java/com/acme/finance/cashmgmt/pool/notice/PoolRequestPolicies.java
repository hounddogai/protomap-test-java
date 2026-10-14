package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolRequestPolicies {
    private PoolRequestPolicies() {}

    public static String poolRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int poolRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 41745.0, in order. */
    public static int poolRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41745.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double poolRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
