package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedNavCheckpointPolicies {
    private WeightedNavCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 41124.0, in order. */
    public static int weightedNavCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41124.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedNavCheckpoint() {
        Policy policy = Retries.defaultPolicy("weighted-nav-checkpoint");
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
}
