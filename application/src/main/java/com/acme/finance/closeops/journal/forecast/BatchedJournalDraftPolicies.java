package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedJournalDraftPolicies {
    private BatchedJournalDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 68132.0, in order. */
    public static int batchedJournalDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68132.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double batchedJournalDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
