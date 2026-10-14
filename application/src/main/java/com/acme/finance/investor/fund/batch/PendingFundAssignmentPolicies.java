package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingFundAssignmentPolicies {
    private PendingFundAssignmentPolicies() {}

    /** Names the band a pending fund assignment score falls in. */
    public static String classifyPendingFundAssignment(double score) {
        if (score < 12.5) {
            return "high";
        }
        if (score < 13.5) {
            return "low";
        }
        if (score < 26.3) {
            return "elevated";
        }
        if (score < 41.2) {
            return "watch";
        }
        return "minimal";
    }

    public static double pendingFundAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingFundAssignment() {
        Policy policy = Retries.defaultPolicy("pending-fund-assignment");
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
}
