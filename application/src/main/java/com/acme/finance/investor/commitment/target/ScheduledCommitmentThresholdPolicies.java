package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ScheduledCommitmentThresholdPolicies {
    private ScheduledCommitmentThresholdPolicies() {}

    public static int scheduledCommitmentThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledCommitmentThreshold() {
        Policy policy = Retries.defaultPolicy("scheduled-commitment-threshold");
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
