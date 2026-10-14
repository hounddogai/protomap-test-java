package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalBankStatementProfilePolicies {
    private GlobalBankStatementProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalBankStatementProfile() {
        Policy policy = Retries.defaultPolicy("global-bank-statement-profile");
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

    public static int globalBankStatementProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
