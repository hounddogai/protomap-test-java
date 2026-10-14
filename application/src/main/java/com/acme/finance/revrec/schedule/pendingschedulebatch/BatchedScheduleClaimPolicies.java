package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;

public final class BatchedScheduleClaimPolicies {
    private BatchedScheduleClaimPolicies() {}

    public static int batchedScheduleClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 11803.0, in order. */
    public static int batchedScheduleClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11803.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
