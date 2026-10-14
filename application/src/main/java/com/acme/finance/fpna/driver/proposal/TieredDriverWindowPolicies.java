package com.acme.finance.fpna.driver.proposal;

import java.util.List;

public final class TieredDriverWindowPolicies {
    private TieredDriverWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 70467.0, in order. */
    public static int tieredDriverWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70467.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int tieredDriverWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
