package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityMappingEngines {
    private LiquidityMappingEngines() {}

    public static LiquidityMappingEngine defaultLiquidityMappingEngine() {
        return new LiquidityMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquidityMappingAdjuster(43.2),
                        new CapLiquidityMappingAdjuster(40848.0),
                        new PercentLiquidityMappingAdjuster(-20.8),
                        new TitleLiquidityMappingAdjuster(new HashMap<>(Map.of("online", 1.37, "central", 1.02, "south", 1.13))),
                        new RoundingLiquidityMappingAdjuster(0.1))),
                new ArrayList<>(),
                3.7,
                78141.8);
    }
}
