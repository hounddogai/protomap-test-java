package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DefaultPerformanceObligationMappingPolicies {
    private DefaultPerformanceObligationMappingPolicies() {}

    public static double defaultPerformanceObligationMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a default performance obligation mapping score falls in. */
    public static String classifyDefaultPerformanceObligationMapping(double score) {
        if (score < 6.9) {
            return "high";
        }
        if (score < 25.5) {
            return "minimal";
        }
        if (score < 41.0) {
            return "low";
        }
        if (score < 78.9) {
            return "medium";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultPerformanceObligationMapping() {
        Policy policy = Retries.defaultPolicy("default-performance-obligation-mapping");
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

    public static String defaultPerformanceObligationMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
