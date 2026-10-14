package com.acme.finance.closeops.elimination.preference;

import java.util.List;

public final class EliminationPreferencePolicies {
    private EliminationPreferencePolicies() {}

    public static int eliminationPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 45126.0, in order. */
    public static int eliminationPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45126.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
