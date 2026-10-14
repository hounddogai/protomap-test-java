package com.acme.finance.cashmgmt.cashposition.rule;

/** Where a cash position score is in its life cycle. */
public enum CashPositionScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CashPositionScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
