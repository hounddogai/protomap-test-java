package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledRightOfUseAssignmentPolicies {
    private ScheduledRightOfUseAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledRightOfUseAssignment() {
        Policy policy = Retries.defaultPolicy("scheduled-right-of-use-assignment");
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

    public static double scheduledRightOfUseAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a scheduled right of use assignment score falls in. */
    public static String classifyScheduledRightOfUseAssignment(double score) {
        if (score < 29.1) {
            return "ok";
        }
        if (score < 81.9) {
            return "elevated";
        }
        return "high";
    }

    public static String scheduledRightOfUseAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
