package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingTaxLotSegmentPolicies {
    private PendingTaxLotSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingTaxLotSegment() {
        Policy policy = Retries.defaultPolicy("pending-tax-lot-segment");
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

    public static String pendingTaxLotSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
