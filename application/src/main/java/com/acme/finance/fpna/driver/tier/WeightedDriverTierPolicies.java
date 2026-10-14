package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class WeightedDriverTierPolicies {
    private WeightedDriverTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedDriverTier() {
        Policy policy = Retries.defaultPolicy("weighted-driver-tier");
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

    /** Counts how many amounts fit in a budget of 14690.0, in order. */
    public static int weightedDriverTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14690.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
