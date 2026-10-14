package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.numbers.Numbers;

public final class ReconciliationDraftPolicies {
    private ReconciliationDraftPolicies() {}

    public static double reconciliationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.87;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a reconciliation draft score falls in. */
    public static String classifyReconciliationDraft(double score) {
        if (score < 40.5) {
            return "critical";
        }
        if (score < 78.4) {
            return "medium";
        }
        if (score < 100.0) {
            return "elevated";
        }
        return "low";
    }
}
