package com.acme.finance.investor.distribution.threshold;

import java.util.List;

public final class DistributionMetricPolicies {
    private DistributionMetricPolicies() {}

    public static int distributionMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 66597.0, in order. */
    public static int distributionMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66597.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
