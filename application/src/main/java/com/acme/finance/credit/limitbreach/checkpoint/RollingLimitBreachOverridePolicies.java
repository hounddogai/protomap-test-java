package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;

public final class RollingLimitBreachOverridePolicies {
    private RollingLimitBreachOverridePolicies() {}

    public static int rollingLimitBreachOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 83189.0, in order. */
    public static int rollingLimitBreachOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83189.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
