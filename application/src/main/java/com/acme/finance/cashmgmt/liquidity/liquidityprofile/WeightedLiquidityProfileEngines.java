package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedLiquidityProfileEngines {
    private WeightedLiquidityProfileEngines() {}

    public static WeightedLiquidityProfileEngine defaultWeightedLiquidityProfileEngine() {
        return new WeightedLiquidityProfileEngine(
                new ArrayList<>(List.of(
                        new NameWeightedLiquidityProfileAdjuster(new HashMap<>(Map.of("south", 1.37))),
                        new CapWeightedLiquidityProfileAdjuster(49357.0),
                        new TieredWeightedLiquidityProfileAdjuster(
                                new ArrayList<>(List.of(1659.0, 4697.0)),
                                new ArrayList<>(List.of(0.91, 0.85))),
                        new MinimumWeightedLiquidityProfileAdjuster(1.7),
                        new RoundingWeightedLiquidityProfileAdjuster(0.1))),
                new ArrayList<>(),
                0.3,
                13495.4);
    }
}
