package com.acme.finance.closeops.reconciliation.group;

public final class RollingReconciliationSegments {
    private RollingReconciliationSegments() {}

    /** Starts a rolling reconciliation segment in status new. */
    public static RollingReconciliationSegment newRollingReconciliationSegment(String code, String name) {
        return new RollingReconciliationSegment(code, name, 0.0, 0, false, RollingReconciliationSegmentStatus.NEW);
    }
}
