package com.acme.finance.cashmgmt.cashposition.request;

/** Where a cash position checkpoint is in its life cycle. */
public enum CashPositionCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CashPositionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
