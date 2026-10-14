package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** Where a cash position mapping is in its life cycle. */
public enum CashPositionMappingStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CashPositionMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
