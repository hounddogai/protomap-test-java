package com.acme.finance.fpna.allocation.checkpoint;

/** Where a legacy allocation record is in its life cycle. */
public enum LegacyAllocationRecordStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyAllocationRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
