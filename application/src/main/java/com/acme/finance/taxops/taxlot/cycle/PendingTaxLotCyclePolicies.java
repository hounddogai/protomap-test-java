package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingTaxLotCyclePolicies {
    private PendingTaxLotCyclePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingTaxLotCycle() {
        Policy policy = Retries.defaultPolicy("pending-tax-lot-cycle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double pendingTaxLotCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int pendingTaxLotCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
