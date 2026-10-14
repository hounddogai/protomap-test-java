package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalSweepBundlePolicies {
    private GlobalSweepBundlePolicies() {}

    public static int globalSweepBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSweepBundle() {
        Policy policy = Retries.defaultPolicy("global-sweep-bundle");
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
