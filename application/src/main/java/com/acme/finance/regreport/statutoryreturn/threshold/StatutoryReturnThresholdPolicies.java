package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StatutoryReturnThresholdPolicies {
    private StatutoryReturnThresholdPolicies() {}

    public static double statutoryReturnThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnThreshold() {
        Policy policy = Retries.defaultPolicy("statutory-return-threshold");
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
