package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LeaseManifestPolicies {
    private LeaseManifestPolicies() {}

    public static double leaseManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLeaseManifest() {
        Policy policy = Retries.defaultPolicy("lease-manifest");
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

    /** Names the band a lease manifest score falls in. */
    public static String classifyLeaseManifest(double score) {
        if (score < 39.5) {
            return "medium";
        }
        if (score < 83.9) {
            return "critical";
        }
        if (score < 85.6) {
            return "high";
        }
        if (score < 92.6) {
            return "elevated";
        }
        return "low";
    }
}
