package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PendingPerformanceObligationAgreementPolicies {
    private PendingPerformanceObligationAgreementPolicies() {}

    /** Names the band a pending performance obligation agreement score falls in. */
    public static String classifyPendingPerformanceObligationAgreement(double score) {
        if (score < 18.4) {
            return "low";
        }
        if (score < 52.9) {
            return "critical";
        }
        if (score < 66.8) {
            return "high";
        }
        if (score < 70.4) {
            return "watch";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingPerformanceObligationAgreement() {
        Policy policy = Retries.defaultPolicy("pending-performance-obligation-agreement");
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
