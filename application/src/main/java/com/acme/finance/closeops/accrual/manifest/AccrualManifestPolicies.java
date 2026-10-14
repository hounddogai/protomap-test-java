package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

public final class AccrualManifestPolicies {
    private AccrualManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 23464.0, in order. */
    public static int accrualManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23464.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int accrualManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
