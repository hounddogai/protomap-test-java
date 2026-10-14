package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalPerformanceObligationExceptionPolicies {
    private GlobalPerformanceObligationExceptionPolicies() {}

    /** Names the band a global performance obligation exception score falls in. */
    public static String classifyGlobalPerformanceObligationException(double score) {
        if (score < 34.7) {
            return "low";
        }
        if (score < 83.2) {
            return "ok";
        }
        if (score < 85.4) {
            return "elevated";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalPerformanceObligationException() {
        Policy policy = Retries.defaultPolicy("global-performance-obligation-exception");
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

    public static int globalPerformanceObligationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
