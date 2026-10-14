package com.acme.finance.leasing.remeasurement.agreement;

import java.util.List;

public final class RemeasurementProfilePolicies {
    private RemeasurementProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 56954.0, in order. */
    public static int remeasurementProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56954.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int remeasurementProfileSpan(int start, int end) {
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
