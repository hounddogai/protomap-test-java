package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalSpendLimitMetricPolicies {
    private GlobalSpendLimitMetricPolicies() {}

    /** Names the band a global spend limit metric score falls in. */
    public static String classifyGlobalSpendLimitMetric(double score) {
        if (score < 75.0) {
            return "watch";
        }
        if (score < 75.9) {
            return "medium";
        }
        return "ok";
    }

    public static String globalSpendLimitMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSpendLimitMetric() {
        Policy policy = Retries.defaultPolicy("global-spend-limit-metric");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
