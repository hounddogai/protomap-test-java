package com.acme.finance.cashmgmt.sweep.forecast;

/** Where a sweep ledger is in its life cycle. */
public enum SweepLedgerStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SweepLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
