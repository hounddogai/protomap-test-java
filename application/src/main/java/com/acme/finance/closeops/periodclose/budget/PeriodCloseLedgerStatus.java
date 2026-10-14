package com.acme.finance.closeops.periodclose.budget;

/** Where a period close ledger is in its life cycle. */
public enum PeriodCloseLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PeriodCloseLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
