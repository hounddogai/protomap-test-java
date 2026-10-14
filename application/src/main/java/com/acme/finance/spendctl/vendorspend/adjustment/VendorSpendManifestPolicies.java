package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;

public final class VendorSpendManifestPolicies {
    private VendorSpendManifestPolicies() {}

    public static int vendorSpendManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 94804.0, in order. */
    public static int vendorSpendManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94804.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
