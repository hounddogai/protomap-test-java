package com.acme.finance.cashmgmt.cashposition.request;

/** Where a pending cash position request is in its life cycle. */
public enum PendingCashPositionRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingCashPositionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
