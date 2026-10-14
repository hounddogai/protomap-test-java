package com.acme.finance.taxops.filing.threshold;

import java.util.List;

public final class FilingThresholdPolicies {
    private FilingThresholdPolicies() {}

    /** Counts how many amounts fit in a budget of 74769.0, in order. */
    public static int filingThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74769.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
