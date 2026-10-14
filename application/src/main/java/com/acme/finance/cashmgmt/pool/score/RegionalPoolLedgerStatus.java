package com.acme.finance.cashmgmt.pool.score;

/** Where a regional pool ledger is in its life cycle. */
public enum RegionalPoolLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalPoolLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
