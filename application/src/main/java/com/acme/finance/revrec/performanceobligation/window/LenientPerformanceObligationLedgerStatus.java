package com.acme.finance.revrec.performanceobligation.window;

/** Where a lenient performance obligation ledger is in its life cycle. */
public enum LenientPerformanceObligationLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LenientPerformanceObligationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
