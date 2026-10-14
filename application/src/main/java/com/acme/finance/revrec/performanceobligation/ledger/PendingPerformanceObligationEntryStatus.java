package com.acme.finance.revrec.performanceobligation.ledger;

/** Where a pending performance obligation entry is in its life cycle. */
public enum PendingPerformanceObligationEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingPerformanceObligationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
