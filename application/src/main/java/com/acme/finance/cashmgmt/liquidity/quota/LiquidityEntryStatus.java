package com.acme.finance.cashmgmt.liquidity.quota;

/** Where a liquidity entry is in its life cycle. */
public enum LiquidityEntryStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
