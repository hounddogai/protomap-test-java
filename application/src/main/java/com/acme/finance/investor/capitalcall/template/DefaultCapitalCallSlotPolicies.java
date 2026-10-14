package com.acme.finance.investor.capitalcall.template;

import java.util.List;

public final class DefaultCapitalCallSlotPolicies {
    private DefaultCapitalCallSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 88404.0, in order. */
    public static int defaultCapitalCallSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88404.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int defaultCapitalCallSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
