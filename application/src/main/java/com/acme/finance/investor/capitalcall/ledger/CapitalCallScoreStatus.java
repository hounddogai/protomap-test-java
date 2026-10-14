package com.acme.finance.investor.capitalcall.ledger;

/** Where a capital call score is in its life cycle. */
public enum CapitalCallScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CapitalCallScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
