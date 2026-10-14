package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimarySweepTierPolicies {
    private PrimarySweepTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimarySweepTier() {
        Policy policy = Retries.defaultPolicy("primary-sweep-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 80707.0, in order. */
    public static int primarySweepTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80707.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
