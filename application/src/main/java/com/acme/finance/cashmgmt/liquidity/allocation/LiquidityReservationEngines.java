package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityReservationEngines {
    private LiquidityReservationEngines() {}

    public static LiquidityReservationEngine defaultLiquidityReservationEngine() {
        return new LiquidityReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquidityReservationAdjuster(3.9),
                        new PercentLiquidityReservationAdjuster(-3.7),
                        new RoundingLiquidityReservationAdjuster(0.1),
                        new TieredLiquidityReservationAdjuster(
                                new ArrayList<>(List.of(1522.0, 9834.0)),
                                new ArrayList<>(List.of(0.88, 1.0))),
                        new CapLiquidityReservationAdjuster(49614.0))),
                new ArrayList<>(),
                2.4,
                45548.5);
    }
}
