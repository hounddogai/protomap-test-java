package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AllocationBundlePolicies {
    private AllocationBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationBundle() {
        Policy policy = Retries.defaultPolicy("allocation-bundle");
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

    public static double allocationBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
