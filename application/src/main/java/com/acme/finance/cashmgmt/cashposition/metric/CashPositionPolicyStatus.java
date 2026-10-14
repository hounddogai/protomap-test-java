package com.acme.finance.cashmgmt.cashposition.metric;

/** Where a cash position policy is in its life cycle. */
public enum CashPositionPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CashPositionPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
