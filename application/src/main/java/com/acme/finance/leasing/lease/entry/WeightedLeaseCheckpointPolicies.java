package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedLeaseCheckpointPolicies {
    private WeightedLeaseCheckpointPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedLeaseCheckpoint() {
        Policy policy = Retries.defaultPolicy("weighted-lease-checkpoint");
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

    public static String weightedLeaseCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
