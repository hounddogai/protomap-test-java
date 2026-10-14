package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CommitmentLedgerPolicies {
    private CommitmentLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 18552.0, in order. */
    public static int commitmentLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18552.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double commitmentLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
