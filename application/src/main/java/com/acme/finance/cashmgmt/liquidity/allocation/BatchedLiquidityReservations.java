package com.acme.finance.cashmgmt.liquidity.allocation;

public final class BatchedLiquidityReservations {
    private BatchedLiquidityReservations() {}

    /** Starts a batched liquidity reservation in status requested. */
    public static BatchedLiquidityReservation newBatchedLiquidityReservation(String code, String title) {
        return new BatchedLiquidityReservation(
                code,
                title,
                0.0,
                "",
                "",
                "",
                "",
                false,
                0.0,
                BatchedLiquidityReservationStatus.REQUESTED);
    }
}
