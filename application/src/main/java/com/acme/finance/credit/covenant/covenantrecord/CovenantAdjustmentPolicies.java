package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CovenantAdjustmentPolicies {
    private CovenantAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 94796.0, in order. */
    public static int covenantAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94796.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantAdjustment() {
        Policy policy = Retries.defaultPolicy("covenant-adjustment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
