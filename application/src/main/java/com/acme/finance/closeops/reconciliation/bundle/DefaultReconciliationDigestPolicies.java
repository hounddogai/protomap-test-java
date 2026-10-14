package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DefaultReconciliationDigestPolicies {
    private DefaultReconciliationDigestPolicies() {}

    /** Names the band a default reconciliation digest score falls in. */
    public static String classifyDefaultReconciliationDigest(double score) {
        if (score < 27.7) {
            return "medium";
        }
        if (score < 37.1) {
            return "elevated";
        }
        if (score < 68.8) {
            return "critical";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultReconciliationDigest() {
        Policy policy = Retries.defaultPolicy("default-reconciliation-digest");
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

    public static double defaultReconciliationDigestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int defaultReconciliationDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
