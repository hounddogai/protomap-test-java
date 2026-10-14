package com.acme.finance.revrec.deferral.adjustment;

/** Where a default deferral segment is in its life cycle. */
public enum DefaultDeferralSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultDeferralSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
