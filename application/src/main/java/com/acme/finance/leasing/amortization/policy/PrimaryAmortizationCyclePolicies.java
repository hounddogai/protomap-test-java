package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryAmortizationCyclePolicies {
    private PrimaryAmortizationCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryAmortizationCycle() {
        Policy policy = Retries.defaultPolicy("primary-amortization-cycle");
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

    public static int primaryAmortizationCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a primary amortization cycle score falls in. */
    public static String classifyPrimaryAmortizationCycle(double score) {
        if (score < 86.3) {
            return "minimal";
        }
        if (score < 92.7) {
            return "watch";
        }
        if (score < 97.0) {
            return "ok";
        }
        return "elevated";
    }
}
