package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalReconciliationCyclePolicies {
    private GlobalReconciliationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalReconciliationCycle() {
        Policy policy = Retries.defaultPolicy("global-reconciliation-cycle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double globalReconciliationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.48;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
