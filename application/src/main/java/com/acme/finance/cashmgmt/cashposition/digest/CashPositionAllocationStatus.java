package com.acme.finance.cashmgmt.cashposition.digest;

/** Where a cash position allocation is in its life cycle. */
public enum CashPositionAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CashPositionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
