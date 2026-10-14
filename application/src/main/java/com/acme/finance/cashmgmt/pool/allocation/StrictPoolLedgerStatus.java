package com.acme.finance.cashmgmt.pool.allocation;

/** Where a strict pool ledger is in its life cycle. */
public enum StrictPoolLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictPoolLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
