package com.acme.finance.cashmgmt.cashposition.digest;

/** Where a cash position slot is in its life cycle. */
public enum CashPositionSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CashPositionSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
