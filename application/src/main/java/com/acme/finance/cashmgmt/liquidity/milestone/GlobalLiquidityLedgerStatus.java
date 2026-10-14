package com.acme.finance.cashmgmt.liquidity.milestone;

/** Where a global liquidity ledger is in its life cycle. */
public enum GlobalLiquidityLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalLiquidityLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
