package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CappedSweepBundlePolicies {
    private CappedSweepBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedSweepBundle() {
        Policy policy = Retries.defaultPolicy("capped-sweep-bundle");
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

    public static double cappedSweepBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.06;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int cappedSweepBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
