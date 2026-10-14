package com.acme.finance.investor.allocation.cycle;

import java.util.List;

public final class RegionalAllocationMetricPolicies {
    private RegionalAllocationMetricPolicies() {}

    public static int regionalAllocationMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 13754.0, in order. */
    public static int regionalAllocationMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13754.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
