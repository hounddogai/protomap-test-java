package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CreditLineAssignmentPolicies {
    private CreditLineAssignmentPolicies() {}

    public static int creditLineAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineAssignment() {
        Policy policy = Retries.defaultPolicy("credit-line-assignment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
