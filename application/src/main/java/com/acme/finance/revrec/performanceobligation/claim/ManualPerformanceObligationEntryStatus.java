package com.acme.finance.revrec.performanceobligation.claim;

/** Where a manual performance obligation entry is in its life cycle. */
public enum ManualPerformanceObligationEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualPerformanceObligationEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
