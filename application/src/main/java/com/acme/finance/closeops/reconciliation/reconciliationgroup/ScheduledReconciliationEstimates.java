package com.acme.finance.closeops.reconciliation.reconciliationgroup;

public final class ScheduledReconciliationEstimates {
    private ScheduledReconciliationEstimates() {}

    /** Starts a scheduled reconciliation estimate in status new. */
    public static ScheduledReconciliationEstimate newScheduledReconciliationEstimate(String code, String name) {
        return new ScheduledReconciliationEstimate(
                code,
                name,
                0.0,
                0,
                0,
                "",
                0.0,
                ScheduledReconciliationEstimateStatus.NEW);
    }
}
