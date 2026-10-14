package com.acme.finance.fpna.allocation.window;

import java.util.List;

public final class BatchedAllocationSnapshotPolicies {
    private BatchedAllocationSnapshotPolicies() {}

    public static int batchedAllocationSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 26180.0, in order. */
    public static int batchedAllocationSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26180.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
