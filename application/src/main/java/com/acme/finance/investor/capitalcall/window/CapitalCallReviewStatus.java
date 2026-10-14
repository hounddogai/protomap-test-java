package com.acme.finance.investor.capitalcall.window;

/** Where a capital call review is in its life cycle. */
public enum CapitalCallReviewStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CapitalCallReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
