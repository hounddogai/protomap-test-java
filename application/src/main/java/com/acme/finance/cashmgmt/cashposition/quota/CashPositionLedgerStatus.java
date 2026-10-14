package com.acme.finance.cashmgmt.cashposition.quota;

/** Where a cash position ledger is in its life cycle. */
public enum CashPositionLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CashPositionLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
