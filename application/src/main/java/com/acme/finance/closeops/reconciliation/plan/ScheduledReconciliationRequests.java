package com.acme.finance.closeops.reconciliation.plan;

public final class ScheduledReconciliationRequests {
    private ScheduledReconciliationRequests() {}

    /** Starts a scheduled reconciliation request in status open. */
    public static ScheduledReconciliationRequest newScheduledReconciliationRequest(String code, String title) {
        return new ScheduledReconciliationRequest(
                code,
                title,
                0,
                0.0,
                "",
                "",
                ScheduledReconciliationRequestStatus.OPEN);
    }
}
