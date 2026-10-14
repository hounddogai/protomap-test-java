package com.acme.finance.fpna.allocation.mapping;

/** Where a seasonal allocation exception is in its life cycle. */
public enum SeasonalAllocationExceptionStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalAllocationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
