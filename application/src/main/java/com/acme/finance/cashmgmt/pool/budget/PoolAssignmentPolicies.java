package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolAssignmentPolicies {
    private PoolAssignmentPolicies() {}

    public static int poolAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 67408.0, in order. */
    public static int poolAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67408.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String poolAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
