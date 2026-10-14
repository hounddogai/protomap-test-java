package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public final class ReconciliationSegments {
    private ReconciliationSegments() {}

    /** Starts a reconciliation segment in status open. */
    public static ReconciliationSegment newReconciliationSegment(String code, String title) {
        return new ReconciliationSegment(
                code,
                title,
                "",
                "",
                "",
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                ReconciliationSegmentStatus.OPEN);
    }
}
