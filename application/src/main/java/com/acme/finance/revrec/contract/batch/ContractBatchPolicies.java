package com.acme.finance.revrec.contract.batch;

import java.util.List;

public final class ContractBatchPolicies {
    private ContractBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 82771.0, in order. */
    public static int contractBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82771.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int contractBatchSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
