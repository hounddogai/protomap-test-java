package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityEstimateEngines {
    private LiquidityEstimateEngines() {}

    public static LiquidityEstimateEngine defaultLiquidityEstimateEngine(Registry flags) {
        return new LiquidityEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentLiquidityEstimateAdjuster(-5.4),
                        new SourceLiquidityEstimateAdjuster(new HashMap<>(Map.of("west", 0.84, "retail", 1.36))),
                        new FlaggedLiquidityEstimateAdjuster(flags, "liquidity-estimate-seasonal", 9.7),
                        new LiquidityEstimateRateOffsetAdjuster(1.14),
                        new TieredLiquidityEstimateAdjuster(
                                new ArrayList<>(List.of(1166.0, 4885.0, 8923.0, 9324.0)),
                                new ArrayList<>(List.of(0.92, 0.88, 0.84, 1.07))),
                        new MinimumLiquidityEstimateAdjuster(38.7))),
                new ArrayList<>(),
                1.1,
                60366.6);
    }
}
