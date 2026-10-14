package com.acme.finance.leasing.lease.leasepreference;

import java.util.List;

public final class RollingLeasePreferencePolicies {
    private RollingLeasePreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 11673.0, in order. */
    public static int rollingLeasePreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11673.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rollingLeasePreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
