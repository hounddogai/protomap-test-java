package com.acme.finance.taxops.filing.variance;

import java.util.List;

public final class FilingSummaryPolicies {
    private FilingSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 75999.0, in order. */
    public static int filingSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75999.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
