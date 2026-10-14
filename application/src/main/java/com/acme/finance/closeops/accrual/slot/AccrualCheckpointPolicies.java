package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AccrualCheckpointPolicies {
    private AccrualCheckpointPolicies() {}

    public static int accrualCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 3593.0, in order. */
    public static int accrualCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3593.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double accrualCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
