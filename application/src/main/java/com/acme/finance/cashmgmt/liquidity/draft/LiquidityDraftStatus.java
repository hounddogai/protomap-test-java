package com.acme.finance.cashmgmt.liquidity.draft;

/** Where a liquidity draft is in its life cycle. */
public enum LiquidityDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
