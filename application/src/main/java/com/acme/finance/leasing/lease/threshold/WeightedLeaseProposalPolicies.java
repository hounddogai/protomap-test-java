package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedLeaseProposalPolicies {
    private WeightedLeaseProposalPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedLeaseProposal() {
        Policy policy = Retries.defaultPolicy("weighted-lease-proposal");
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

    /** Names the band a weighted lease proposal score falls in. */
    public static String classifyWeightedLeaseProposal(double score) {
        if (score < 1.9) {
            return "low";
        }
        if (score < 39.9) {
            return "high";
        }
        if (score < 44.0) {
            return "elevated";
        }
        if (score < 76.1) {
            return "watch";
        }
        return "ok";
    }
}
