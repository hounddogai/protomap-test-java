package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackConsolidationAllocationPolicies {
    private FallbackConsolidationAllocationPolicies() {}

    /** Names the band a fallback consolidation allocation score falls in. */
    public static String classifyFallbackConsolidationAllocation(double score) {
        if (score < 17.1) {
            return "high";
        }
        if (score < 73.7) {
            return "minimal";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackConsolidationAllocation() {
        Policy policy = Retries.defaultPolicy("fallback-consolidation-allocation");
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

    public static int fallbackConsolidationAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double fallbackConsolidationAllocationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
