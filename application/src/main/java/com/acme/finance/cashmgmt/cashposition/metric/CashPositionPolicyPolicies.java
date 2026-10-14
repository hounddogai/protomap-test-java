package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CashPositionPolicyPolicies {
    private CashPositionPolicyPolicies() {}

    public static double cashPositionPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionPolicy() {
        Policy policy = Retries.defaultPolicy("cash-position-policy");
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

    /** Names the band a cash position policy score falls in. */
    public static String classifyCashPositionPolicy(double score) {
        if (score < 22.1) {
            return "medium";
        }
        if (score < 35.0) {
            return "critical";
        }
        if (score < 53.5) {
            return "ok";
        }
        if (score < 81.4) {
            return "low";
        }
        return "high";
    }
}
