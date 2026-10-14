package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class TaxReturnAllocationPolicies {
    private TaxReturnAllocationPolicies() {}

    public static int taxReturnAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnAllocation() {
        Policy policy = Retries.defaultPolicy("tax-return-allocation");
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
}
