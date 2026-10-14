package com.acme.finance.regreport.filing.rule;

import java.util.List;

public final class FilingRulePolicies {
    private FilingRulePolicies() {}

    /** Counts how many amounts fit in a budget of 11248.0, in order. */
    public static int filingRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11248.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int filingRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
