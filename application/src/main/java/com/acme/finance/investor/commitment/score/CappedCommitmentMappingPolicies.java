package com.acme.finance.investor.commitment.score;

import java.util.List;

public final class CappedCommitmentMappingPolicies {
    private CappedCommitmentMappingPolicies() {}

    public static int cappedCommitmentMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 26443.0, in order. */
    public static int cappedCommitmentMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26443.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
