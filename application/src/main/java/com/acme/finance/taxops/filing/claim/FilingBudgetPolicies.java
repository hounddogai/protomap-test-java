package com.acme.finance.taxops.filing.claim;

import java.util.List;

public final class FilingBudgetPolicies {
    private FilingBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 45910.0, in order. */
    public static int filingBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45910.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
