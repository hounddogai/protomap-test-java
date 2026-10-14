package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackAllocationForecastPolicies {
    private FallbackAllocationForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackAllocationForecast() {
        Policy policy = Retries.defaultPolicy("fallback-allocation-forecast");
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

    public static double fallbackAllocationForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.05;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
