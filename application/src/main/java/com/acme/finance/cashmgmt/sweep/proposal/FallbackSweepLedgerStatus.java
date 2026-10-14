package com.acme.finance.cashmgmt.sweep.proposal;

/** Where a fallback sweep ledger is in its life cycle. */
public enum FallbackSweepLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackSweepLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
