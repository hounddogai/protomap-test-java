package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CommitmentThresholdPolicies {
    private CommitmentThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentThreshold() {
        Policy policy = Retries.defaultPolicy("commitment-threshold");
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

    public static int commitmentThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
