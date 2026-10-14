package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class SeasonalApprovalChainPlanPolicies {
    private SeasonalApprovalChainPlanPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalApprovalChainPlan() {
        Policy policy = Retries.defaultPolicy("seasonal-approval-chain-plan");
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

    public static int seasonalApprovalChainPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String seasonalApprovalChainPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
