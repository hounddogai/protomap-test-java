package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientCovenantVariancePolicies {
    private LenientCovenantVariancePolicies() {}

    public static String lenientCovenantVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a lenient covenant variance score falls in. */
    public static String classifyLenientCovenantVariance(double score) {
        if (score < 37.1) {
            return "watch";
        }
        if (score < 83.9) {
            return "high";
        }
        if (score < 85.9) {
            return "medium";
        }
        return "critical";
    }

    public static int lenientCovenantVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientCovenantVariance() {
        Policy policy = Retries.defaultPolicy("lenient-covenant-variance");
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
