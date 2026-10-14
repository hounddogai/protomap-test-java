package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalCommitmentMappingPolicies {
    private GlobalCommitmentMappingPolicies() {}

    /** Names the band a global commitment mapping score falls in. */
    public static String classifyGlobalCommitmentMapping(double score) {
        if (score < 46.8) {
            return "medium";
        }
        if (score < 53.6) {
            return "minimal";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalCommitmentMapping() {
        Policy policy = Retries.defaultPolicy("global-commitment-mapping");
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

    public static int globalCommitmentMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
