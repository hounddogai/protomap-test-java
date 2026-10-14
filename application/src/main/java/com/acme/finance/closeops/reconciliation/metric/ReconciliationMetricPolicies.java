package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationMetricPolicies {
    private ReconciliationMetricPolicies() {}

    /** Names the band a reconciliation metric score falls in. */
    public static String classifyReconciliationMetric(double score) {
        if (score < 3.7) {
            return "watch";
        }
        if (score < 43.1) {
            return "ok";
        }
        if (score < 57.8) {
            return "critical";
        }
        return "low";
    }

    public static String reconciliationMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int reconciliationMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
