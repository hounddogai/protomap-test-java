package com.acme.finance.cashmgmt.cashposition.positiontemplate;

/** Where a cash position segment is in its life cycle. */
public enum CashPositionSegmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CashPositionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
