package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;

public final class SeasonalProvisionAdjustmentPolicies {
    private SeasonalProvisionAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 70408.0, in order. */
    public static int seasonalProvisionAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70408.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalProvisionAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
