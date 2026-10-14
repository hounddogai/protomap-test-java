package com.acme.finance.leasing.amortization.audit;

import java.util.List;

public final class LegacyAmortizationAdjustmentPolicies {
    private LegacyAmortizationAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 13125.0, in order. */
    public static int legacyAmortizationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13125.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int legacyAmortizationAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
