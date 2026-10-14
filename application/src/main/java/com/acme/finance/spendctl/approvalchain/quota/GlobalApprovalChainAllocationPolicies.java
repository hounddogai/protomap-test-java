package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalApprovalChainAllocationPolicies {
    private GlobalApprovalChainAllocationPolicies() {}

    public static String globalApprovalChainAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalApprovalChainAllocation() {
        Policy policy = Retries.defaultPolicy("global-approval-chain-allocation");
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
