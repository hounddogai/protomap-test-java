package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReceiptManifestPolicies {
    private ReceiptManifestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptManifest() {
        Policy policy = Retries.defaultPolicy("receipt-manifest");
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

    public static double receiptManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
