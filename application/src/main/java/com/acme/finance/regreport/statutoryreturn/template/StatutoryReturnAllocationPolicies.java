package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StatutoryReturnAllocationPolicies {
    private StatutoryReturnAllocationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnAllocation() {
        Policy policy = Retries.defaultPolicy("statutory-return-allocation");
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

    /** Names the band a statutory return allocation score falls in. */
    public static String classifyStatutoryReturnAllocation(double score) {
        if (score < 47.3) {
            return "watch";
        }
        if (score < 69.6) {
            return "low";
        }
        return "medium";
    }
}
