package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackSpendLimitBundlePolicies {
    private FallbackSpendLimitBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackSpendLimitBundle() {
        Policy policy = Retries.defaultPolicy("fallback-spend-limit-bundle");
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

    public static int fallbackSpendLimitBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double fallbackSpendLimitBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
