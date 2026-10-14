package com.acme.finance.cashmgmt.cashposition.template;

/** Where a cash position assignment is in its life cycle. */
public enum CashPositionAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CashPositionAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
