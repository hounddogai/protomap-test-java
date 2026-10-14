package com.acme.finance.investor.capitalcall.callestimate;

/** Where a capital call ledger is in its life cycle. */
public enum CapitalCallLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CapitalCallLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
