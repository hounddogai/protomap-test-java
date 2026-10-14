package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientPerformanceObligationProfilePolicies {
    private LenientPerformanceObligationProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientPerformanceObligationProfile() {
        Policy policy = Retries.defaultPolicy("lenient-performance-obligation-profile");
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

    public static double lenientPerformanceObligationProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
