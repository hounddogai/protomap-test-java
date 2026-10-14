package com.acme.finance.investor.capitalcall.ledger;

/** Where a lenient capital call ledger is in its life cycle. */
public enum LenientCapitalCallLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientCapitalCallLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
