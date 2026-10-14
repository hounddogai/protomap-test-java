package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReceiptScorePolicies {
    private ReceiptScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptScore() {
        Policy policy = Retries.defaultPolicy("receipt-score");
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

    public static double receiptScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
