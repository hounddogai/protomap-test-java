package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class StrictApprovalChainSummaryPolicies {
    private StrictApprovalChainSummaryPolicies() {}

    /** Names the band a strict approval chain summary score falls in. */
    public static String classifyStrictApprovalChainSummary(double score) {
        if (score < 17.6) {
            return "low";
        }
        if (score < 32.7) {
            return "watch";
        }
        if (score < 81.8) {
            return "elevated";
        }
        if (score < 88.6) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictApprovalChainSummary() {
        Policy policy = Retries.defaultPolicy("strict-approval-chain-summary");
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
}
