package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityThresholdEngines {
    private LiquidityThresholdEngines() {}

    public static LiquidityThresholdEngine defaultLiquidityThresholdEngine() {
        return new LiquidityThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredLiquidityThresholdAdjuster(
                                new ArrayList<>(List.of(1668.0, 2554.0, 3839.0)),
                                new ArrayList<>(List.of(0.8, 1.12, 1.16))),
                        new CapLiquidityThresholdAdjuster(44397.0),
                        new LiquidityThresholdVersionOffsetAdjuster(1.12),
                        new RoundingLiquidityThresholdAdjuster(0.1))),
                new ArrayList<>(),
                4.3,
                16864.2);
    }
}
