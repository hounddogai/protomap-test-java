package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RenewalCyclePolicies {
    private RenewalCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalCycle() {
        Policy policy = Retries.defaultPolicy("renewal-cycle");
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

    public static int renewalCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a renewal cycle score falls in. */
    public static String classifyRenewalCycle(double score) {
        if (score < 48.7) {
            return "watch";
        }
        if (score < 79.3) {
            return "medium";
        }
        return "high";
    }
}
