package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLiquidityMappingEngines {
    private GlobalLiquidityMappingEngines() {}

    public static GlobalLiquidityMappingEngine defaultGlobalLiquidityMappingEngine() {
        return new GlobalLiquidityMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalLiquidityMappingAdjuster(29.3),
                        new PercentGlobalLiquidityMappingAdjuster(24.1),
                        new GlobalLiquidityMappingStartsAtOffsetAdjuster(0.64),
                        new RoundingGlobalLiquidityMappingAdjuster(0.05))),
                new ArrayList<>(),
                2.3,
                13615.5);
    }
}
