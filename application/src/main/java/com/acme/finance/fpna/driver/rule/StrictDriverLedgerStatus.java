package com.acme.finance.fpna.driver.rule;

/** Where a strict driver ledger is in its life cycle. */
public enum StrictDriverLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictDriverLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
