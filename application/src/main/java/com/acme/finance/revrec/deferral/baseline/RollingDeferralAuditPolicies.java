package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingDeferralAuditPolicies {
    private RollingDeferralAuditPolicies() {}

    public static int rollingDeferralAuditSpan(int start, int end) {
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
    public static int probeRollingDeferralAudit() {
        Policy policy = Retries.defaultPolicy("rolling-deferral-audit");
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
