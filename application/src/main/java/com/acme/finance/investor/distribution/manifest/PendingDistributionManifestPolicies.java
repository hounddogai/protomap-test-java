package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingDistributionManifestPolicies {
    private PendingDistributionManifestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingDistributionManifest() {
        Policy policy = Retries.defaultPolicy("pending-distribution-manifest");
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

    public static String pendingDistributionManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
