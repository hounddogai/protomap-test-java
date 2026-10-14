package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackPoolLedgerPolicies {
    private FallbackPoolLedgerPolicies() {}

    public static int fallbackPoolLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double fallbackPoolLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 77429.0, in order. */
    public static int fallbackPoolLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77429.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
