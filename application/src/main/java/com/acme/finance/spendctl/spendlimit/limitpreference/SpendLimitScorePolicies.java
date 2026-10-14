package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

public final class SpendLimitScorePolicies {
    private SpendLimitScorePolicies() {}

    /** Counts how many amounts fit in a budget of 41864.0, in order. */
    public static int spendLimitScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41864.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int spendLimitScoreSpan(int start, int end) {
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
