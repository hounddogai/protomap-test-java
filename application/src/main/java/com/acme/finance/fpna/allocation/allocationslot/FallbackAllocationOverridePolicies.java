package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackAllocationOverridePolicies {
    private FallbackAllocationOverridePolicies() {}

    public static String fallbackAllocationOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a fallback allocation override score falls in. */
    public static String classifyFallbackAllocationOverride(double score) {
        if (score < 9.5) {
            return "high";
        }
        if (score < 11.0) {
            return "elevated";
        }
        if (score < 35.0) {
            return "ok";
        }
        if (score < 64.2) {
            return "watch";
        }
        return "medium";
    }

    public static double fallbackAllocationOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackAllocationOverride() {
        Policy policy = Retries.defaultPolicy("fallback-allocation-override");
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
}
