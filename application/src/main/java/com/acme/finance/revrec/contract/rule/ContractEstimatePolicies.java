package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ContractEstimatePolicies {
    private ContractEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractEstimate() {
        Policy policy = Retries.defaultPolicy("contract-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int contractEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
