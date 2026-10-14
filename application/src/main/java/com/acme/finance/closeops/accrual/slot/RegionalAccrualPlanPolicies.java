package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalAccrualPlanPolicies {
    private RegionalAccrualPlanPolicies() {}

    /** Names the band a regional accrual plan score falls in. */
    public static String classifyRegionalAccrualPlan(double score) {
        if (score < 6.3) {
            return "ok";
        }
        if (score < 39.6) {
            return "high";
        }
        if (score < 51.5) {
            return "minimal";
        }
        if (score < 94.6) {
            return "medium";
        }
        return "critical";
    }

    public static int regionalAccrualPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalAccrualPlan() {
        Policy policy = Retries.defaultPolicy("regional-accrual-plan");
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

    public static String regionalAccrualPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
