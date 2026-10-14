package com.acme.finance.leasing.amortization.overrideitem;

import java.util.List;

public final class AmortizationOverridePolicies {
    private AmortizationOverridePolicies() {}

    public static int amortizationOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 92745.0, in order. */
    public static int amortizationOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92745.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
