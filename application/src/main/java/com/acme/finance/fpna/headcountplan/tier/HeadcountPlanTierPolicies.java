package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;

public final class HeadcountPlanTierPolicies {
    private HeadcountPlanTierPolicies() {}

    public static int headcountPlanTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 3336.0, in order. */
    public static int headcountPlanTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3336.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
