package com.acme.finance.cashmgmt.cashposition.template;

/** Where a cash position entry is in its life cycle. */
public enum CashPositionEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CashPositionEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
