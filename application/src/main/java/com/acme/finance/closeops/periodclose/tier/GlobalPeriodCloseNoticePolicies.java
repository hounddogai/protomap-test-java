package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalPeriodCloseNoticePolicies {
    private GlobalPeriodCloseNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalPeriodCloseNotice() {
        Policy policy = Retries.defaultPolicy("global-period-close-notice");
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

    public static double globalPeriodCloseNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
