package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DeferralRulePolicies {
    private DeferralRulePolicies() {}

    public static int deferralRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDeferralRule() {
        Policy policy = Retries.defaultPolicy("deferral-rule");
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
