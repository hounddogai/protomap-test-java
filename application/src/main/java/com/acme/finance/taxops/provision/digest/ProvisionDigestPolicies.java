package com.acme.finance.taxops.provision.digest;

import java.util.List;

public final class ProvisionDigestPolicies {
    private ProvisionDigestPolicies() {}

    public static int provisionDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 37856.0, in order. */
    public static int provisionDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37856.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
