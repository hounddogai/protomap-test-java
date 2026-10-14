package com.acme.finance.revrec.performanceobligation.obligationledger;

/** Where a global performance obligation ledger is in its life cycle. */
public enum GlobalPerformanceObligationLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalPerformanceObligationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
