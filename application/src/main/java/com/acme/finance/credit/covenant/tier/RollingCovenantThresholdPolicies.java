package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingCovenantThresholdPolicies {
    private RollingCovenantThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingCovenantThreshold() {
        Policy policy = Retries.defaultPolicy("rolling-covenant-threshold");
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

    public static String rollingCovenantThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
