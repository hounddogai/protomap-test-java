package com.acme.finance.cashmgmt.liquidity.digest;

/** Where a liquidity ledger is in its life cycle. */
public enum LiquidityLedgerStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LiquidityLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
