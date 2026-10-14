package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DistributionAssignmentPolicies {
    private DistributionAssignmentPolicies() {}

    /** Names the band a distribution assignment score falls in. */
    public static String classifyDistributionAssignment(double score) {
        if (score < 69.5) {
            return "medium";
        }
        if (score < 81.8) {
            return "ok";
        }
        return "high";
    }

    public static int distributionAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double distributionAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionAssignment() {
        Policy policy = Retries.defaultPolicy("distribution-assignment");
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
}
