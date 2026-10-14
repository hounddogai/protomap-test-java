package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class NexusVariancePolicies {
    private NexusVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusVariance() {
        Policy policy = Retries.defaultPolicy("nexus-variance");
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

    /** Counts how many amounts fit in a budget of 92232.0, in order. */
    public static int nexusVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92232.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
