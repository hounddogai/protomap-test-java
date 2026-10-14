package com.acme.finance.investor.allocation.allocationvariance;

import java.util.List;

public final class StrictAllocationCyclePolicies {
    private StrictAllocationCyclePolicies() {}

    public static int strictAllocationCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 90651.0, in order. */
    public static int strictAllocationCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90651.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
