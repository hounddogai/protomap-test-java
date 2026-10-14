package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.HashMap;

public final class LiquidityReservations {
    private LiquidityReservations() {}

    /** Starts a liquidity reservation in status requested. */
    public static LiquidityReservation newLiquidityReservation(String code, String title) {
        return new LiquidityReservation(
                code,
                title,
                "",
                0.0,
                0.0,
                false,
                new HashMap<>(),
                "",
                0,
                0.0,
                LiquidityReservationStatus.REQUESTED);
    }
}
