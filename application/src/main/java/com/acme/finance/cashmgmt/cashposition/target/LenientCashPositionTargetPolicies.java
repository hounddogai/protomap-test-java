package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;

public final class LenientCashPositionTargetPolicies {
    private LenientCashPositionTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 32554.0, in order. */
    public static int lenientCashPositionTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 32554.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientCashPositionTargetSpan(int start, int end) {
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
