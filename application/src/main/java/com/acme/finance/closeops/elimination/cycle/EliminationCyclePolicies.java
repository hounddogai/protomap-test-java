package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class EliminationCyclePolicies {
    private EliminationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeEliminationCycle() {
        Policy policy = Retries.defaultPolicy("elimination-cycle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double eliminationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
