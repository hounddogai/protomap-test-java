package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WeightedAccrualAuditPolicies {
    private WeightedAccrualAuditPolicies() {}

    /** Names the band a weighted accrual audit score falls in. */
    public static String classifyWeightedAccrualAudit(double score) {
        if (score < 9.5) {
            return "ok";
        }
        if (score < 49.1) {
            return "low";
        }
        if (score < 81.7) {
            return "critical";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedAccrualAudit() {
        Policy policy = Retries.defaultPolicy("weighted-accrual-audit");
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

    public static String weightedAccrualAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
