package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class AccrualAdjustmentPolicies {
    private AccrualAdjustmentPolicies() {}

    /** Names the band a accrual adjustment score falls in. */
    public static String classifyAccrualAdjustment(double score) {
        if (score < 27.8) {
            return "watch";
        }
        if (score < 37.9) {
            return "high";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualAdjustment() {
        Policy policy = Retries.defaultPolicy("accrual-adjustment");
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
