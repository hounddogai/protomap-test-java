package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AccrualWindowPolicies {
    private AccrualWindowPolicies() {}

    /** Names the band a accrual window score falls in. */
    public static String classifyAccrualWindow(double score) {
        if (score < 29.5) {
            return "elevated";
        }
        if (score < 66.2) {
            return "high";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualWindow() {
        Policy policy = Retries.defaultPolicy("accrual-window");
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
