package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictLimitBreachEstimatePolicies {
    private StrictLimitBreachEstimatePolicies() {}

    public static double strictLimitBreachEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictLimitBreachEstimate() {
        Policy policy = Retries.defaultPolicy("strict-limit-breach-estimate");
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
}
