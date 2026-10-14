package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ProvisionPlanPolicies {
    private ProvisionPlanPolicies() {}

    /** Names the band a provision plan score falls in. */
    public static String classifyProvisionPlan(double score) {
        if (score < 22.3) {
            return "low";
        }
        if (score < 28.7) {
            return "high";
        }
        if (score < 39.4) {
            return "critical";
        }
        return "watch";
    }

    public static int provisionPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionPlan() {
        Policy policy = Retries.defaultPolicy("provision-plan");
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

    public static double provisionPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
