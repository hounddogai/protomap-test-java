package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class BatchedPurchaseCardAdjustmentPolicies {
    private BatchedPurchaseCardAdjustmentPolicies() {}

    public static double batchedPurchaseCardAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedPurchaseCardAdjustment() {
        Policy policy = Retries.defaultPolicy("batched-purchase-card-adjustment");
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
