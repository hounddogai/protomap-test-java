package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AllocationPolicyPolicies {
    private AllocationPolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAllocationPolicy() {
        Policy policy = Retries.defaultPolicy("allocation-policy");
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

    public static String allocationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
