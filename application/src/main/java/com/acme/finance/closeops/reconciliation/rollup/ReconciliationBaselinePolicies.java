package com.acme.finance.closeops.reconciliation.rollup;

public final class ReconciliationBaselinePolicies {
    private ReconciliationBaselinePolicies() {}

    public static int reconciliationBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a reconciliation baseline score falls in. */
    public static String classifyReconciliationBaseline(double score) {
        if (score < 57.2) {
            return "critical";
        }
        if (score < 74.2) {
            return "high";
        }
        return "low";
    }
}
