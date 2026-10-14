package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationPreferencePolicies {
    private ReconciliationPreferencePolicies() {}

    /** Names the band a reconciliation preference score falls in. */
    public static String classifyReconciliationPreference(double score) {
        if (score < 45.4) {
            return "minimal";
        }
        if (score < 69.6) {
            return "critical";
        }
        if (score < 86.7) {
            return "elevated";
        }
        return "ok";
    }

    public static double reconciliationPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.56;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
