package com.acme.finance.fpna.allocation.policy;

import java.util.List;

public final class StrictAllocationPolicyPolicies {
    private StrictAllocationPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 77899.0, in order. */
    public static int strictAllocationPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77899.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int strictAllocationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
