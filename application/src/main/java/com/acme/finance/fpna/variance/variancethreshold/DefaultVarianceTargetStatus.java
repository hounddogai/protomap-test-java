package com.acme.finance.fpna.variance.variancethreshold;

/** Where a default variance target is in its life cycle. */
public enum DefaultVarianceTargetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    DefaultVarianceTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
