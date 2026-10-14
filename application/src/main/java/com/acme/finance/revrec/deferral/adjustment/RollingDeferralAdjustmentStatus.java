package com.acme.finance.revrec.deferral.adjustment;

/** Where a rolling deferral adjustment is in its life cycle. */
public enum RollingDeferralAdjustmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RollingDeferralAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
