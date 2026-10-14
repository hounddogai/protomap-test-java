package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalApprovalChainTargetPolicies {
    private SeasonalApprovalChainTargetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalApprovalChainTarget() {
        Policy policy = Retries.defaultPolicy("seasonal-approval-chain-target");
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

    public static int seasonalApprovalChainTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
