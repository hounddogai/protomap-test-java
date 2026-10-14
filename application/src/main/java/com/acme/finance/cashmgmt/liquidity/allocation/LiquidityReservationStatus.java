package com.acme.finance.cashmgmt.liquidity.allocation;

/** Where a liquidity reservation is in its life cycle. */
public enum LiquidityReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
