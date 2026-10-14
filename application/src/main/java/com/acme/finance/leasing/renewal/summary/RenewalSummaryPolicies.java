package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RenewalSummaryPolicies {
    private RenewalSummaryPolicies() {}

    /** Names the band a renewal summary score falls in. */
    public static String classifyRenewalSummary(double score) {
        if (score < 25.6) {
            return "low";
        }
        if (score < 26.7) {
            return "critical";
        }
        if (score < 33.3) {
            return "medium";
        }
        if (score < 62.6) {
            return "ok";
        }
        return "high";
    }

    public static double renewalSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int renewalSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRenewalSummary() {
        Policy policy = Retries.defaultPolicy("renewal-summary");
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
}
