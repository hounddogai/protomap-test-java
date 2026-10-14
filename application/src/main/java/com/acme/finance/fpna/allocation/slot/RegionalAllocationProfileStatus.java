package com.acme.finance.fpna.allocation.slot;

/** Where a regional allocation profile is in its life cycle. */
public enum RegionalAllocationProfileStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalAllocationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
