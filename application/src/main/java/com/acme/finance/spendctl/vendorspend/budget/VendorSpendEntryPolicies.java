package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;

public final class VendorSpendEntryPolicies {
    private VendorSpendEntryPolicies() {}

    public static int vendorSpendEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 10019.0, in order. */
    public static int vendorSpendEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10019.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
