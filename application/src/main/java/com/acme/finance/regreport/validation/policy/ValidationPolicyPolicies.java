package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ValidationPolicyPolicies {
    private ValidationPolicyPolicies() {}

    public static int validationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeValidationPolicy() {
        Policy policy = Retries.defaultPolicy("validation-policy");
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
