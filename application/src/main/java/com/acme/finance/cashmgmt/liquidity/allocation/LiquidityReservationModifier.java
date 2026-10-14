package com.acme.finance.cashmgmt.liquidity.allocation;

/** One step of the liquidity reservation calculation. */
public interface LiquidityReservationModifier {
    String describe();

    double adjust(LiquidityReservation item, double value);
}
