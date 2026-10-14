package com.acme.finance.investor.capitalcall.manifest;

/** Where a pending capital call draft is in its life cycle. */
public enum PendingCapitalCallDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCapitalCallDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
