package com.acme.finance.credit.limitbreach.metric;

import java.util.List;

public final class LimitBreachMetricPolicies {
    private LimitBreachMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 20077.0, in order. */
    public static int limitBreachMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20077.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int limitBreachMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
