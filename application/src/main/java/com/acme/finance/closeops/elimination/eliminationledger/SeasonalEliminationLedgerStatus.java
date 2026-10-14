package com.acme.finance.closeops.elimination.eliminationledger;

/** Where a seasonal elimination ledger is in its life cycle. */
public enum SeasonalEliminationLedgerStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalEliminationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
