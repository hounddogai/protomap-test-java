package com.acme.finance.cashmgmt.liquidity.allocation;

/** Where a batched liquidity reservation is in its life cycle. */
public enum BatchedLiquidityReservationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedLiquidityReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
