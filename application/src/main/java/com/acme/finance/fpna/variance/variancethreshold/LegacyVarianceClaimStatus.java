package com.acme.finance.fpna.variance.variancethreshold;

/** Where a legacy variance claim is in its life cycle. */
public enum LegacyVarianceClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyVarianceClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
