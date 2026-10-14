package com.acme.finance.cashmgmt.cashposition.request;

/** Where a cash position request is in its life cycle. */
public enum CashPositionRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CashPositionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
