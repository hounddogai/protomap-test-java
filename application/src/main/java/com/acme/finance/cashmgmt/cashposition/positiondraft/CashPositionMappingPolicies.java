package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.List;

public final class CashPositionMappingPolicies {
    private CashPositionMappingPolicies() {}

    public static int cashPositionMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 1244.0, in order. */
    public static int cashPositionMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1244.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
