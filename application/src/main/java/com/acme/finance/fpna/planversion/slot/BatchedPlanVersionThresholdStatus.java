package com.acme.finance.fpna.planversion.slot;

/** Where a batched plan version threshold is in its life cycle. */
public enum BatchedPlanVersionThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedPlanVersionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
