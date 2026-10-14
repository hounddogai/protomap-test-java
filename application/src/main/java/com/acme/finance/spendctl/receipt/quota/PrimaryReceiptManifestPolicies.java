package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PrimaryReceiptManifestPolicies {
    private PrimaryReceiptManifestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryReceiptManifest() {
        Policy policy = Retries.defaultPolicy("primary-receipt-manifest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double primaryReceiptManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
