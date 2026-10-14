package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LeaseSnapshotPolicies {
    private LeaseSnapshotPolicies() {}

    public static double leaseSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 53290.0, in order. */
    public static int leaseSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 53290.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
