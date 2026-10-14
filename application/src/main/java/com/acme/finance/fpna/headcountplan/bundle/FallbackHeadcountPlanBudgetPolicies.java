package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;

public final class FallbackHeadcountPlanBudgetPolicies {
    private FallbackHeadcountPlanBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 86885.0, in order. */
    public static int fallbackHeadcountPlanBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86885.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int fallbackHeadcountPlanBudgetSpan(int start, int end) {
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
