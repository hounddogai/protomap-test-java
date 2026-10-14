package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationVariancePolicies {
    private ReconciliationVariancePolicies() {}

    public static double reconciliationVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String reconciliationVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a reconciliation variance score falls in. */
    public static String classifyReconciliationVariance(double score) {
        if (score < 54.5) {
            return "critical";
        }
        if (score < 56.9) {
            return "ok";
        }
        if (score < 84.9) {
            return "elevated";
        }
        if (score < 92.4) {
            return "medium";
        }
        return "minimal";
    }
}
