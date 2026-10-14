package com.acme.finance.leasing.amortization.exception;

import java.util.List;

public final class LenientAmortizationSummaryPolicies {
    private LenientAmortizationSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 46958.0, in order. */
    public static int lenientAmortizationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46958.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientAmortizationSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
