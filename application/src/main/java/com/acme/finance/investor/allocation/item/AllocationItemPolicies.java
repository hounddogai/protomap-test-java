package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AllocationItemPolicies {
    private AllocationItemPolicies() {}

    /** Counts how many amounts fit in a budget of 46306.0, in order. */
    public static int allocationItemBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46306.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationItem() {
        Policy policy = Retries.defaultPolicy("allocation-item");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
