package com.acme.finance.revrec.deferral.estimate;

import java.util.List;

public final class DeferralForecastPolicies {
    private DeferralForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 78392.0, in order. */
    public static int deferralForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78392.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int deferralForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
