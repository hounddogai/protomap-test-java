package com.acme.finance.cashmgmt.cashposition.positionquota;

/** Where a batched cash position request is in its life cycle. */
public enum BatchedCashPositionRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedCashPositionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
