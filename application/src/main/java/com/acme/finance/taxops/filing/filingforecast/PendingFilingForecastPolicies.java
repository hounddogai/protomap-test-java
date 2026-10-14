package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;

public final class PendingFilingForecastPolicies {
    private PendingFilingForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 18176.0, in order. */
    public static int pendingFilingForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18176.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int pendingFilingForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
