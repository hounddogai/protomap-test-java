package com.acme.finance.revrec.performanceobligation.ledger;

/** Where a performance obligation ledger is in its life cycle. */
public enum PerformanceObligationLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PerformanceObligationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
