package com.acme.finance.fpna.variance.metric;

import java.util.List;

public final class VarianceAllocationPolicies {
    private VarianceAllocationPolicies() {}

    public static int varianceAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 6189.0, in order. */
    public static int varianceAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6189.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
