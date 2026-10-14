package com.acme.finance.fpna.planversion.slot;

/** Where a batched plan version slot is in its life cycle. */
public enum BatchedPlanVersionSlotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedPlanVersionSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
