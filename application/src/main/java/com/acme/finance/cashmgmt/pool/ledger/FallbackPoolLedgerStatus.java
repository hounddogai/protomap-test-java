package com.acme.finance.cashmgmt.pool.ledger;

/** Where a fallback pool ledger is in its life cycle. */
public enum FallbackPoolLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPoolLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
