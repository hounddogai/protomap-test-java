package com.acme.finance.cashmgmt.liquidity.allocation;

/** One step of the batched liquidity reservation calculation. */
public interface BatchedLiquidityReservationModifier {
    String describe();

    double adjust(BatchedLiquidityReservation item, double value);
}
