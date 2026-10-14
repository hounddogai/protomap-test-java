package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedConsolidationSnapshotPolicies {
    private BatchedConsolidationSnapshotPolicies() {}

    public static String batchedConsolidationSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 38067.0, in order. */
    public static int batchedConsolidationSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38067.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
