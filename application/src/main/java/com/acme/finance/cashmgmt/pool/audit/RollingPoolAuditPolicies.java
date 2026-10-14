package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RollingPoolAuditPolicies {
    private RollingPoolAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingPoolAudit() {
        Policy policy = Retries.defaultPolicy("rolling-pool-audit");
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

    public static String rollingPoolAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
