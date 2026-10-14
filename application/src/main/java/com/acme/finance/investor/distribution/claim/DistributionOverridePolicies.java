package com.acme.finance.investor.distribution.claim;

import java.util.List;

public final class DistributionOverridePolicies {
    private DistributionOverridePolicies() {}

    public static int distributionOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 52112.0, in order. */
    public static int distributionOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52112.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
