package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ManualPolicyBreachAssignmentPolicies {
    private ManualPolicyBreachAssignmentPolicies() {}

    public static int manualPolicyBreachAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualPolicyBreachAssignment() {
        Policy policy = Retries.defaultPolicy("manual-policy-breach-assignment");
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
