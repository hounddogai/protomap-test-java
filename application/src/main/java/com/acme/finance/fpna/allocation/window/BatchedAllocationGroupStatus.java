package com.acme.finance.fpna.allocation.window;

/** Where a batched allocation group is in its life cycle. */
public enum BatchedAllocationGroupStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedAllocationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
