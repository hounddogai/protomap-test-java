package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class NexusCheckpointPolicies {
    private NexusCheckpointPolicies() {}

    public static int nexusCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusCheckpoint() {
        Policy policy = Retries.defaultPolicy("nexus-checkpoint");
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
