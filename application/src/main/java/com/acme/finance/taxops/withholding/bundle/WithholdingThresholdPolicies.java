package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

public final class WithholdingThresholdPolicies {
    private WithholdingThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 16181.0, in order. */
    public static int withholdingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16181.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int withholdingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
