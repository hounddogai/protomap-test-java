package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ContractMilestonePolicies {
    private ContractMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractMilestone() {
        Policy policy = Retries.defaultPolicy("contract-milestone");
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

    public static int contractMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
