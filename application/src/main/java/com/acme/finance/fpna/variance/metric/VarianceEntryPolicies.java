package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class VarianceEntryPolicies {
    private VarianceEntryPolicies() {}

    /** Names the band a variance entry score falls in. */
    public static String classifyVarianceEntry(double score) {
        if (score < 11.3) {
            return "low";
        }
        if (score < 15.9) {
            return "critical";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVarianceEntry() {
        Policy policy = Retries.defaultPolicy("variance-entry");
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
}
