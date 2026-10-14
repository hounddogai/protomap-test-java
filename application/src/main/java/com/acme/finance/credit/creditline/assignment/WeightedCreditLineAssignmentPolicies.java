package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedCreditLineAssignmentPolicies {
    private WeightedCreditLineAssignmentPolicies() {}

    /** Names the band a weighted credit line assignment score falls in. */
    public static String classifyWeightedCreditLineAssignment(double score) {
        if (score < 52.3) {
            return "elevated";
        }
        if (score < 74.3) {
            return "critical";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedCreditLineAssignment() {
        Policy policy = Retries.defaultPolicy("weighted-credit-line-assignment");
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

    public static int weightedCreditLineAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
