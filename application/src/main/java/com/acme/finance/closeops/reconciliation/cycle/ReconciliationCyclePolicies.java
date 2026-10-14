package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReconciliationCyclePolicies {
    private ReconciliationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReconciliationCycle() {
        Policy policy = Retries.defaultPolicy("reconciliation-cycle");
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

    /** Names the band a reconciliation cycle score falls in. */
    public static String classifyReconciliationCycle(double score) {
        if (score < 6.6) {
            return "minimal";
        }
        if (score < 8.6) {
            return "high";
        }
        if (score < 81.8) {
            return "low";
        }
        if (score < 84.1) {
            return "elevated";
        }
        return "medium";
    }
}
