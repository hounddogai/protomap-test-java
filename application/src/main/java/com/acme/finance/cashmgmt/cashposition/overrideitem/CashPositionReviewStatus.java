package com.acme.finance.cashmgmt.cashposition.overrideitem;

/** Where a cash position review is in its life cycle. */
public enum CashPositionReviewStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CashPositionReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
