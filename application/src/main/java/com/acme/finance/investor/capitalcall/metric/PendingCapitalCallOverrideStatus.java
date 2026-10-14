package com.acme.finance.investor.capitalcall.metric;

/** Where a pending capital call override is in its life cycle. */
public enum PendingCapitalCallOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCapitalCallOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
