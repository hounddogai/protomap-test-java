package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalVarianceSlotPolicies {
    private RegionalVarianceSlotPolicies() {}

    public static int regionalVarianceSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalVarianceSlot() {
        Policy policy = Retries.defaultPolicy("regional-variance-slot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
