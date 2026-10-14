package com.acme.finance.regreport.filing.template;

import java.util.List;

public final class SeasonalFilingTierPolicies {
    private SeasonalFilingTierPolicies() {}

    /** Counts how many amounts fit in a budget of 43940.0, in order. */
    public static int seasonalFilingTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43940.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalFilingTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
