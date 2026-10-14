package com.acme.finance.cashmgmt.liquidity.liquiditytier;

/** Where a legacy liquidity tier is in its life cycle. */
public enum LegacyLiquidityTierStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LegacyLiquidityTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
