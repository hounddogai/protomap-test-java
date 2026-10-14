package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledDeferralAssignmentPolicies {
    private ScheduledDeferralAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledDeferralAssignment() {
        Policy policy = Retries.defaultPolicy("scheduled-deferral-assignment");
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

    public static String scheduledDeferralAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
