package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** Where a cash position plan is in its life cycle. */
public enum CashPositionPlanStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CashPositionPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
